package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class ep6 implements Runnable {
    public final byte a;
    public final jp6 b;

    public ep6(jp6 jp6Var, byte b) {
        this.a = b;
        this.b = jp6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                jp6Var.a0();
                return;
            default:
                Activity parentActivity = jp6Var.getParentActivity();
                Activity parentActivity2 = jp6Var.getParentActivity();
                aq3 aq3Var = rha.m;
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
