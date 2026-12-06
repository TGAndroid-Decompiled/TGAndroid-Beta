package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class pq6 implements Runnable {
    public final byte a;
    public final vq6 b;

    public pq6(vq6 vq6Var, byte b) {
        this.a = b;
        this.b = vq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vq6 vq6Var = this.b;
        switch (b) {
            case 0:
                vq6Var.b0();
                return;
            default:
                Activity parentActivity = vq6Var.getParentActivity();
                Activity parentActivity2 = vq6Var.getParentActivity();
                br3 br3Var = dka.m;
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
