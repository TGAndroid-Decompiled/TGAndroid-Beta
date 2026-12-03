package defpackage;

import android.os.Bundle;
public final class dq2 implements Runnable {
    public final byte a;
    public final nq2 b;

    public dq2(nq2 nq2Var, byte b) {
        this.a = b;
        this.b = nq2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nq2 nq2Var = this.b;
        switch (b) {
            case 0:
                nq2Var.q1.d.f3.g1(1, nq2Var.K1.b);
                nq2Var.h1.a(false, true);
                nq2Var.p0 = true;
                it4 it4Var = nq2Var.t1;
                ol.u1(it4Var.r);
                it4Var.r.clearFocus();
                return;
            case 1:
                nq2Var.s1.d.f3.g1(1, nq2Var.K1.b);
                nq2Var.i1.a(false, true);
                nq2Var.p0 = true;
                it4 it4Var2 = nq2Var.u1;
                ol.u1(it4Var2.r);
                it4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", nq2Var.k1);
                nq2Var.p1.presentFragment(new np2(bundle));
                nq2Var.dismiss();
                return;
        }
    }
}
