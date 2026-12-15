package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class ps6 implements Runnable {
    public final byte a;
    public final us6 b;

    public ps6(us6 us6Var, byte b) {
        this.a = b;
        this.b = us6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        us6 us6Var = this.b;
        switch (b) {
            case 0:
                us6Var.c0();
                return;
            default:
                Activity parentActivity = us6Var.getParentActivity();
                Activity parentActivity2 = us6Var.getParentActivity();
                rr3 rr3Var = cma.m;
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
