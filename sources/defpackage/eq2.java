package defpackage;

import android.os.Bundle;
public final class eq2 implements Runnable {
    public final byte a;
    public final oq2 b;

    public eq2(oq2 oq2Var, byte b) {
        this.a = b;
        this.b = oq2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                oq2Var.q1.d.f3.g1(1, oq2Var.K1.b);
                oq2Var.h1.a(false, true);
                oq2Var.p0 = true;
                st4 st4Var = oq2Var.t1;
                pl.v1(st4Var.r);
                st4Var.r.clearFocus();
                return;
            case 1:
                oq2Var.s1.d.f3.g1(1, oq2Var.K1.b);
                oq2Var.i1.a(false, true);
                oq2Var.p0 = true;
                st4 st4Var2 = oq2Var.u1;
                pl.v1(st4Var2.r);
                st4Var2.r.clearFocus();
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", oq2Var.k1);
                oq2Var.p1.presentFragment(new op2(bundle));
                oq2Var.dismiss();
                return;
        }
    }
}
