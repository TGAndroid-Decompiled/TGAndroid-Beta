package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class er7 implements Runnable {
    public final byte a;
    public final gr7 b;
    public final long c;

    public er7(gr7 gr7Var, long j, byte b) {
        this.a = b;
        this.b = gr7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gr7 gr7Var = this.b;
        switch (b) {
            case 0:
                gr7Var.a.presentFragment(bw1.ga(j));
                return;
            case 1:
                gr7Var.a.presentFragment(ProfileActivity.Q2(j));
                return;
            default:
                xq7 xq7Var = gr7Var.a;
                Activity parentActivity = xq7Var.getParentActivity();
                int i = xtb.wj;
                stb stbVar = gr7Var.b;
                t31 v = b41.v(parentActivity, xq7Var, null, 1, this.c, 1, xtb.v0(i, stbVar), xtb.v0(xtb.yj, stbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
