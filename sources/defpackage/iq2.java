package defpackage;

import android.os.Bundle;
public final class iq2 implements Runnable {
    public final byte a;
    public final sq2 b;

    public iq2(sq2 sq2Var, byte b) {
        this.a = b;
        this.b = sq2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sq2 sq2Var = this.b;
        switch (b) {
            case 0:
                sq2Var.q1.d.g3.g1(1, sq2Var.K1.b);
                sq2Var.h1.a(false, true);
                sq2Var.p0 = true;
                wt4 wt4Var = sq2Var.t1;
                ul.v1(wt4Var.r);
                wt4Var.r.clearFocus();
                return;
            case 1:
                sq2Var.s1.d.g3.g1(1, sq2Var.K1.b);
                sq2Var.i1.a(false, true);
                sq2Var.p0 = true;
                wt4 wt4Var2 = sq2Var.u1;
                ul.v1(wt4Var2.r);
                wt4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", sq2Var.k1);
                sq2Var.p1.presentFragment(new sp2(bundle));
                sq2Var.dismiss();
                return;
        }
    }
}
