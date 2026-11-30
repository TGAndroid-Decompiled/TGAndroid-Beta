package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class eo7 implements Runnable {
    public final byte a;
    public final go7 b;
    public final long c;

    public eo7(go7 go7Var, long j, byte b) {
        this.a = b;
        this.b = go7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        go7 go7Var = this.b;
        switch (b) {
            case 0:
                go7Var.a.presentFragment(cv1.ga(j));
                return;
            case 1:
                go7Var.a.presentFragment(ProfileActivity.P2(j));
                return;
            default:
                zn7 zn7Var = go7Var.a;
                Activity parentActivity = zn7Var.getParentActivity();
                int i = pqb.wj;
                kqb kqbVar = go7Var.b;
                w21 v = e31.v(parentActivity, zn7Var, null, 1, this.c, 1, pqb.v0(i, kqbVar), pqb.v0(pqb.yj, kqbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
