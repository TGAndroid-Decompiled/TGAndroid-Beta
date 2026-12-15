package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class us6 implements Runnable {
    public final byte a;
    public final zs6 b;

    public us6(zs6 zs6Var, byte b) {
        this.a = b;
        this.b = zs6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zs6 zs6Var = this.b;
        switch (b) {
            case 0:
                zs6Var.c0();
                return;
            default:
                Activity parentActivity = zs6Var.getParentActivity();
                Activity parentActivity2 = zs6Var.getParentActivity();
                ur3 ur3Var = ima.m;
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
