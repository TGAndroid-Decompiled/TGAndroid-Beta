package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class en6 implements Runnable {
    public final byte a;
    public final jn6 b;

    public en6(jn6 jn6Var, byte b) {
        this.a = b;
        this.b = jn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jn6 jn6Var = this.b;
        switch (b) {
            case 0:
                jn6Var.Z();
                return;
            default:
                Activity parentActivity = jn6Var.getParentActivity();
                Activity parentActivity2 = jn6Var.getParentActivity();
                ep3 ep3Var = kfa.m;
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
