package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class k18 implements Runnable {
    public final byte a;
    public final m18 b;
    public final long c;

    public k18(m18 m18Var, long j, byte b) {
        this.a = b;
        this.b = m18Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.a.presentFragment(rx1.ra(j));
                return;
            case 1:
                m18Var.a.presentFragment(ProfileActivity.m3(j));
                return;
            default:
                y08 y08Var = m18Var.a;
                Activity parentActivity = y08Var.getParentActivity();
                int i = ord.oj;
                krd krdVar = m18Var.b;
                q51 v = x51.v(parentActivity, y08Var, null, 1, this.c, 1, ord.u0(i, krdVar), ord.u0(ord.qj, krdVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
