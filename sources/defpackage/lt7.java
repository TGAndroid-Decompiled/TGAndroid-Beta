package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class lt7 implements Runnable {
    public final byte a;
    public final nt7 b;
    public final long c;

    public lt7(nt7 nt7Var, long j, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.a.presentFragment(kw1.ga(j));
                return;
            case 1:
                nt7Var.a.presentFragment(ProfileActivity.a3(j));
                return;
            default:
                zs7 zs7Var = nt7Var.a;
                Activity parentActivity = zs7Var.getParentActivity();
                int i = nwb.uj;
                iwb iwbVar = nt7Var.b;
                e41 v = m41.v(parentActivity, zs7Var, null, 1, this.c, 1, nwb.w0(i, iwbVar), nwb.w0(nwb.wj, iwbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
