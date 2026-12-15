package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class ss6 implements Runnable {
    public final byte a;
    public final xs6 b;

    public ss6(xs6 xs6Var, byte b) {
        this.a = b;
        this.b = xs6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xs6 xs6Var = this.b;
        switch (b) {
            case 0:
                xs6Var.c0();
                return;
            default:
                Activity parentActivity = xs6Var.getParentActivity();
                Activity parentActivity2 = xs6Var.getParentActivity();
                ur3 ur3Var = gma.m;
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
