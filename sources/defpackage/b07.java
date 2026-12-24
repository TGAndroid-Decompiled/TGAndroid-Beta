package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class b07 implements Runnable {
    public final byte a;
    public final f07 b;

    public b07(f07 f07Var, byte b) {
        this.a = b;
        this.b = f07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f07 f07Var = this.b;
        switch (b) {
            case 0:
                f07Var.i0();
                return;
            default:
                Activity parentActivity = f07Var.getParentActivity();
                Activity parentActivity2 = f07Var.getParentActivity();
                qv3 qv3Var = wva.m;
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
