package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class rs6 implements Runnable {
    public final byte a;
    public final ws6 b;

    public rs6(ws6 ws6Var, byte b) {
        this.a = b;
        this.b = ws6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ws6 ws6Var = this.b;
        switch (b) {
            case 0:
                ws6Var.c0();
                return;
            default:
                Activity parentActivity = ws6Var.getParentActivity();
                Activity parentActivity2 = ws6Var.getParentActivity();
                tr3 tr3Var = fma.m;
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
