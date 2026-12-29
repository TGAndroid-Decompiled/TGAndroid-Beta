package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class cu6 implements Runnable {
    public final byte a;
    public final gu6 b;

    public cu6(gu6 gu6Var, byte b) {
        this.a = b;
        this.b = gu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gu6 gu6Var = this.b;
        switch (b) {
            case 0:
                gu6Var.j0();
                return;
            default:
                Activity parentActivity = gu6Var.getParentActivity();
                Activity parentActivity2 = gu6Var.getParentActivity();
                ks3 ks3Var = ana.m;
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
