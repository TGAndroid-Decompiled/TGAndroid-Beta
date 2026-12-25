package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class b18 implements Runnable {
    public final byte a;
    public final d18 b;
    public final long c;

    public b18(d18 d18Var, long j, byte b) {
        this.a = b;
        this.b = d18Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        d18 d18Var = this.b;
        switch (b) {
            case 0:
                d18Var.a.presentFragment(wx1.oa(j));
                return;
            case 1:
                d18Var.a.presentFragment(ProfileActivity.m3(j));
                return;
            default:
                o08 o08Var = d18Var.a;
                Activity parentActivity = o08Var.getParentActivity();
                int i = d7c.oj;
                z6c z6cVar = d18Var.b;
                u51 v = b61.v(parentActivity, o08Var, null, 1, this.c, 1, d7c.u0(i, z6cVar), d7c.u0(d7c.qj, z6cVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
