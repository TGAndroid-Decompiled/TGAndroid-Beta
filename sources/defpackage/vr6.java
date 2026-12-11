package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class vr6 implements Runnable {
    public final byte a;
    public final zr6 b;

    public vr6(zr6 zr6Var, byte b) {
        this.a = b;
        this.b = zr6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zr6 zr6Var = this.b;
        switch (b) {
            case 0:
                zr6Var.c0();
                return;
            default:
                Activity parentActivity = zr6Var.getParentActivity();
                Activity parentActivity2 = zr6Var.getParentActivity();
                dr3 dr3Var = ska.m;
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
