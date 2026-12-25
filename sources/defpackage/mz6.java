package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class mz6 implements Runnable {
    public final byte a;
    public final qz6 b;

    public mz6(qz6 qz6Var, byte b) {
        this.a = b;
        this.b = qz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qz6 qz6Var = this.b;
        switch (b) {
            case 0:
                qz6Var.i0();
                return;
            default:
                Activity parentActivity = qz6Var.getParentActivity();
                Activity parentActivity2 = qz6Var.getParentActivity();
                ov3 ov3Var = wua.m;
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
