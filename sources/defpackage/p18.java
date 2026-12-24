package defpackage;

import android.app.Activity;
import org.telegram.ui.ProfileActivity;
public final class p18 implements Runnable {
    public final byte a;
    public final r18 b;
    public final long c;

    public p18(r18 r18Var, long j, byte b) {
        this.a = b;
        this.b = r18Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        r18 r18Var = this.b;
        switch (b) {
            case 0:
                r18Var.a.presentFragment(yx1.na(j));
                return;
            case 1:
                r18Var.a.presentFragment(ProfileActivity.m3(j));
                return;
            default:
                c18 c18Var = r18Var.a;
                Activity parentActivity = c18Var.getParentActivity();
                int i = l8c.oj;
                h8c h8cVar = r18Var.b;
                w51 v = d61.v(parentActivity, c18Var, null, 1, this.c, 1, l8c.u0(i, h8cVar), l8c.u0(l8c.qj, h8cVar), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
        }
    }
}
