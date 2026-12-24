package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class fv7 implements Runnable {
    public final byte a;
    public final hv7 b;
    public final long c;

    public fv7(hv7 hv7Var, long j, byte b) {
        this.a = b;
        this.b = hv7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hv7 hv7Var = this.b;
        switch (b) {
            case 0:
                hv7Var.a.presentFragment(zv1.fa(j));
                return;
            case 1:
                hv7Var.a.presentFragment(ProfileActivity.d3(j));
                return;
            default:
                su7 su7Var = hv7Var.a;
                Activity parentActivity = su7Var.getParentActivity();
                int i = p0c.oj;
                k0c k0cVar = hv7Var.b;
                b41 v = j41.v(parentActivity, su7Var, null, 1, this.c, 1, p0c.u0(i, k0cVar), p0c.u0(p0c.qj, k0cVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
