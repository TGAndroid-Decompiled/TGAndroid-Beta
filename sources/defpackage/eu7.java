package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class eu7 implements Runnable {
    public final byte a;
    public final gu7 b;
    public final long c;

    public eu7(gu7 gu7Var, long j, byte b) {
        this.a = b;
        this.b = gu7Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gu7 gu7Var = this.b;
        switch (b) {
            case 0:
                gu7Var.a.presentFragment(yv1.ra(j));
                return;
            case 1:
                gu7Var.a.presentFragment(ProfileActivity.m3(j));
                return;
            default:
                st7 st7Var = gu7Var.a;
                Activity parentActivity = st7Var.getParentActivity();
                int i = aje.oj;
                wie wieVar = gu7Var.b;
                n41 v = u41.v(parentActivity, st7Var, null, 1, this.c, 1, aje.u0(i, wieVar), aje.u0(aje.qj, wieVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
