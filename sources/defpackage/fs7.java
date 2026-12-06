package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class fs7 implements Runnable {
    public final byte a;
    public final hs7 b;
    public final long c;

    public fs7(hs7 hs7Var, long j, byte b) {
        this.a = b;
        this.b = hs7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hs7 hs7Var = this.b;
        switch (b) {
            case 0:
                hs7Var.a.presentFragment(gw1.ga(j));
                return;
            case 1:
                hs7Var.a.presentFragment(ProfileActivity.a3(j));
                return;
            default:
                rr7 rr7Var = hs7Var.a;
                Activity parentActivity = rr7Var.getParentActivity();
                int i = svb.uj;
                nvb nvbVar = hs7Var.b;
                z31 v = h41.v(parentActivity, rr7Var, null, 1, this.c, 1, svb.w0(i, nvbVar), svb.w0(svb.wj, nvbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
