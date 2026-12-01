package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class oq7 implements Runnable {
    public final byte a;
    public final qq7 b;
    public final long c;

    public oq7(qq7 qq7Var, long j, byte b) {
        this.a = b;
        this.b = qq7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qq7 qq7Var = this.b;
        switch (b) {
            case 0:
                qq7Var.a.presentFragment(ov1.ga(j));
                return;
            case 1:
                qq7Var.a.presentFragment(ProfileActivity.Q2(j));
                return;
            default:
                hq7 hq7Var = qq7Var.a;
                Activity parentActivity = hq7Var.getParentActivity();
                int i = etb.wj;
                atb atbVar = qq7Var.b;
                h31 v = p31.v(parentActivity, hq7Var, null, 1, this.c, 1, etb.v0(i, atbVar), etb.v0(etb.yj, atbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
