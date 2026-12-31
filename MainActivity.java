package com.adhkar.unlock;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
  private TextView status;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    LinearLayout l = new LinearLayout(this);
    l.setOrientation(LinearLayout.VERTICAL);
    l.setGravity(Gravity.CENTER);
    l.setPadding(48, 48, 48, 48);
    status = new TextView(this);
    status.setTextSize(22);
    status.setGravity(Gravity.CENTER);
    Button stop = new Button(this);
    stop.setText("إيقاف الأذكار");
    stop.setOnClickListener(v -> {
      getSharedPreferences("s", 0).edit().putBoolean("on", false).apply();
      stopService(new Intent(this, DhikrService.class));
      status.setText("الأذكار متوقفة");
    });
    Button start = new Button(this);
    start.setText("تشغيل الأذكار");
    start.setOnClickListener(v -> start());
    l.addView(status); l.addView(start); l.addView(stop);
    setContentView(l);
  }
  private void start() {
    if (!Settings.canDrawOverlays(this)) {
      status.setText("فعّل «الظهور فوق التطبيقات» ثم ارجع واضغط تشغيل");
      startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
          Uri.parse("package:" + getPackageName())));
      return;
    }
    getSharedPreferences("s", 0).edit().putBoolean("on", true).apply();
    startForegroundService(new Intent(this, DhikrService.class));
    status.setText("الأذكار تعمل، اقفل الهاتف ثم افتحه للتجربة");
  }
}
