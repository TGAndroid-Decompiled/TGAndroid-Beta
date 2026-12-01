package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class fp6 implements Runnable {
    public final byte a;
    public final kp6 b;

    public fp6(kp6 kp6Var, byte b) {
        this.a = b;
        this.b = kp6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kp6 kp6Var = this.b;
        switch (b) {
            case 0:
                kp6Var.a0();
                return;
            default:
                Activity parentActivity = kp6Var.getParentActivity();
                Activity parentActivity2 = kp6Var.getParentActivity();
                bq3 bq3Var = uha.m;
                boolean z = parentActivity2.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false);
                SharedPreferences.Editor edit = parentActivity.getSharedPreferences("shapedetector_conf", 0).edit();
                if (z) {
                    edit.clear();
                } else {
                    edit.putBoolean("learning", true);
                }
                edit.apply();
                return;
        }
    }
}
