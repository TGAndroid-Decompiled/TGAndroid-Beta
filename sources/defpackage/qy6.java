package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class qy6 implements Runnable {
    public final byte a;
    public final uy6 b;

    public qy6(uy6 uy6Var, byte b) {
        this.a = b;
        this.b = uy6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uy6 uy6Var = this.b;
        switch (b) {
            case 0:
                uy6Var.i0();
                return;
            default:
                Activity parentActivity = uy6Var.getParentActivity();
                Activity parentActivity2 = uy6Var.getParentActivity();
                ju3 ju3Var = gua.m;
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
