package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class tz6 implements Runnable {
    public final byte a;
    public final xz6 b;

    public tz6(xz6 xz6Var, byte b) {
        this.a = b;
        this.b = xz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xz6 xz6Var = this.b;
        switch (b) {
            case 0:
                xz6Var.j0();
                return;
            default:
                Activity parentActivity = xz6Var.getParentActivity();
                Activity parentActivity2 = xz6Var.getParentActivity();
                kv3 kv3Var = ova.m;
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
