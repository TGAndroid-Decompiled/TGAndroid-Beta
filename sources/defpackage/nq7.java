package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class nq7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final long c;

    public nq7(pq7 pq7Var, long j, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.a.presentFragment(ov1.fa(j));
                return;
            case 1:
                pq7Var.a.presentFragment(ProfileActivity.P2(j));
                return;
            default:
                gq7 gq7Var = pq7Var.a;
                Activity parentActivity = gq7Var.getParentActivity();
                int i = ctb.wj;
                ysb ysbVar = pq7Var.b;
                h31 v = p31.v(parentActivity, gq7Var, null, 1, this.c, 1, ctb.v0(i, ysbVar), ctb.v0(ctb.yj, ysbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
