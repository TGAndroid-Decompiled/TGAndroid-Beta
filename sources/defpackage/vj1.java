package defpackage;

import android.view.View;
import java.io.Serializable;
public final class vj1 implements xva, vd, aqc {
    public final sk1 a;

    public vj1(sk1 sk1Var) {
        this.a = sk1Var;
    }

    @Override
    public final int b() {
        return this.a.R0;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        sk1 sk1Var = this.a;
        wj1 wj1Var = sk1Var.s1;
        int i = sk1Var.o0;
        long j = sk1Var.p0;
        int i2 = ((ykc) obj).d;
        if (i2 == 1) {
            if (sk1Var.r0 < pk7.u1(i).n4.i2.f()) {
                if (sk1Var.q0 != null) {
                    pdb pdbVar = sk1Var.m0;
                    qb6 qb6Var = new qb6(30, sk1Var.o0, sk1Var.n0, sk1Var.getContext(), pdbVar);
                    qb6Var.o1(j);
                    qb6Var.m1(sk1Var.q0, true);
                    pk7.u1(i).G0().b(j, sk1Var.q0, new y0(sk1Var, qb6Var, (byte) 17));
                    return;
                }
                return;
            }
            sk1Var.j1 = !sk1Var.j1;
            bm.r(wj1Var);
            bm.h3(wj1Var, 1000L);
            sk1Var.X0.g3.O(true);
        } else if (i2 == 4) {
            sk1Var.m0.presentFragment(new wh1(j));
        }
    }

    @Override
    public final void u(de deVar, int i) {
        this.a.m0.presentFragment(new lkc(6, null));
    }
}
