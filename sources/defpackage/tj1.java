package defpackage;

import android.view.View;
import java.io.Serializable;
public final class tj1 implements csa, td, kkc {
    public final pk1 a;

    public tj1(pk1 pk1Var) {
        this.a = pk1Var;
    }

    @Override
    public final int d() {
        return this.a.R0;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        pk1 pk1Var = this.a;
        uj1 uj1Var = pk1Var.s1;
        int i = pk1Var.o0;
        long j = pk1Var.p0;
        int i2 = ((yfc) obj).d;
        if (i2 == 1) {
            if (pk1Var.r0 < qh7.s1(i).n4.e2.f()) {
                if (pk1Var.q0 != null) {
                    l9b l9bVar = pk1Var.m0;
                    z86 z86Var = new z86(30, pk1Var.o0, pk1Var.n0, pk1Var.getContext(), l9bVar);
                    z86Var.n1(j);
                    z86Var.l1(pk1Var.q0, true);
                    qh7.s1(i).G0().b(j, pk1Var.q0, new y0(pk1Var, z86Var, (byte) 16));
                    return;
                }
                return;
            }
            pk1Var.j1 = !pk1Var.j1;
            ul.r(uj1Var);
            ul.f3(uj1Var, 1000L);
            pk1Var.X0.h3.O(true);
        } else if (i2 == 4) {
            pk1Var.m0.presentFragment(new uh1(j));
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        this.a.m0.presentFragment(new lfc(6, null));
    }
}
