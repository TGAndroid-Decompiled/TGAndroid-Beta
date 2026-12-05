package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class jq6 implements Runnable {
    public final byte a;
    public final pq6 b;

    public jq6(pq6 pq6Var, byte b) {
        this.a = b;
        this.b = pq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq6 pq6Var = this.b;
        switch (b) {
            case 0:
                pq6Var.b0();
                return;
            default:
                Activity parentActivity = pq6Var.getParentActivity();
                Activity parentActivity2 = pq6Var.getParentActivity();
                wq3 wq3Var = sja.m;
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
