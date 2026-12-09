package defpackage;

import android.os.Bundle;
public final class nq2 implements Runnable {
    public final byte a;
    public final xq2 b;

    public nq2(xq2 xq2Var, byte b) {
        this.a = b;
        this.b = xq2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xq2 xq2Var = this.b;
        switch (b) {
            case 0:
                xq2Var.q1.d.g3.g1(1, xq2Var.K1.b);
                xq2Var.h1.a(false, true);
                xq2Var.p0 = true;
                bu4 bu4Var = xq2Var.t1;
                bm.w1(bu4Var.r);
                bu4Var.r.clearFocus();
                return;
            case 1:
                xq2Var.s1.d.g3.g1(1, xq2Var.K1.b);
                xq2Var.i1.a(false, true);
                xq2Var.p0 = true;
                bu4 bu4Var2 = xq2Var.u1;
                bm.w1(bu4Var2.r);
                bu4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", xq2Var.k1);
                xq2Var.p1.presentFragment(new xp2(bundle));
                xq2Var.dismiss();
                return;
        }
    }
}
