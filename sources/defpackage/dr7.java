package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class dr7 implements Runnable {
    public final byte a;
    public final fr7 b;
    public final long c;

    public dr7(fr7 fr7Var, long j, byte b) {
        this.a = b;
        this.b = fr7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        fr7 fr7Var = this.b;
        switch (b) {
            case 0:
                fr7Var.a.presentFragment(bw1.ga(j));
                return;
            case 1:
                fr7Var.a.presentFragment(ProfileActivity.Q2(j));
                return;
            default:
                wq7 wq7Var = fr7Var.a;
                Activity parentActivity = wq7Var.getParentActivity();
                int i = wtb.wj;
                rtb rtbVar = fr7Var.b;
                t31 v = b41.v(parentActivity, wq7Var, null, 1, this.c, 1, wtb.v0(i, rtbVar), wtb.v0(wtb.yj, rtbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
