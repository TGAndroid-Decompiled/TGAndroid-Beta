package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class gq6 implements Runnable {
    public final byte a;
    public final jq6 b;

    public gq6(jq6 jq6Var, byte b) {
        this.a = b;
        this.b = jq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jq6 jq6Var = this.b;
        switch (b) {
            case 0:
                jq6Var.i0();
                return;
            default:
                Activity parentActivity = jq6Var.getParentActivity();
                Activity parentActivity2 = jq6Var.getParentActivity();
                uq3 uq3Var = pga.m;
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
