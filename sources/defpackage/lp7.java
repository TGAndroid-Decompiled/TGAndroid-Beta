package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class lp7 implements Runnable {
    public final byte a;
    public final np7 b;
    public final long c;

    public lp7(np7 np7Var, long j, byte b) {
        this.a = b;
        this.b = np7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        np7 np7Var = this.b;
        switch (b) {
            case 0:
                np7Var.a.presentFragment(cv1.fa(j));
                return;
            case 1:
                np7Var.a.presentFragment(ProfileActivity.P2(j));
                return;
            default:
                ep7 ep7Var = np7Var.a;
                Activity parentActivity = ep7Var.getParentActivity();
                int i = xrb.wj;
                trb trbVar = np7Var.b;
                w21 v = e31.v(parentActivity, ep7Var, null, 1, this.c, 1, xrb.v0(i, trbVar), xrb.v0(xrb.yj, trbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
