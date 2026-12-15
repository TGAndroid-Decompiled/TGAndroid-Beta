package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class au7 implements Runnable {
    public final byte a;
    public final cu7 b;
    public final long c;

    public au7(cu7 cu7Var, long j, byte b) {
        this.a = b;
        this.b = cu7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        cu7 cu7Var = this.b;
        switch (b) {
            case 0:
                cu7Var.a.presentFragment(gw1.da(j));
                return;
            case 1:
                cu7Var.a.presentFragment(ProfileActivity.b3(j));
                return;
            default:
                nt7 nt7Var = cu7Var.a;
                Activity parentActivity = nt7Var.getParentActivity();
                int i = eyb.oj;
                ayb aybVar = cu7Var.b;
                e41 v = m41.v(parentActivity, nt7Var, null, 1, this.c, 1, eyb.u0(i, aybVar), eyb.u0(eyb.qj, aybVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
