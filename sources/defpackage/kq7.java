package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class kq7 implements Runnable {
    public final byte a;
    public final mq7 b;
    public final long c;

    public kq7(mq7 mq7Var, long j, byte b) {
        this.a = b;
        this.b = mq7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        mq7 mq7Var = this.b;
        switch (b) {
            case 0:
                mq7Var.a.presentFragment(ov1.fa(j));
                return;
            case 1:
                mq7Var.a.presentFragment(ProfileActivity.P2(j));
                return;
            default:
                dq7 dq7Var = mq7Var.a;
                Activity parentActivity = dq7Var.getParentActivity();
                int i = zsb.wj;
                vsb vsbVar = mq7Var.b;
                h31 v = p31.v(parentActivity, dq7Var, null, 1, this.c, 1, zsb.v0(i, vsbVar), zsb.v0(zsb.yj, vsbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
