package defpackage;

import android.view.View;
import java.io.Serializable;
public final class oj1 implements jqa, nd, oic {
    public final kk1 a;

    public oj1(kk1 kk1Var) {
        this.a = kk1Var;
    }

    @Override
    public final int c() {
        return this.a.R0;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        kk1 kk1Var = this.a;
        pj1 pj1Var = kk1Var.s1;
        int i = kk1Var.o0;
        long j = kk1Var.p0;
        int i2 = ((cec) obj).d;
        if (i2 == 1) {
            if (kk1Var.r0 < ah7.s1(i).n4.d2.f()) {
                if (kk1Var.q0 != null) {
                    p7b p7bVar = kk1Var.m0;
                    k86 k86Var = new k86(30, kk1Var.o0, kk1Var.n0, kk1Var.getContext(), p7bVar);
                    k86Var.n1(j);
                    k86Var.l1(kk1Var.q0, true);
                    ah7.s1(i).G0().b(j, kk1Var.q0, new y0(kk1Var, k86Var, (byte) 16));
                    return;
                }
                return;
            }
            kk1Var.j1 = !kk1Var.j1;
            pl.r(pj1Var);
            pl.f3(pj1Var, 1000L);
            kk1Var.X0.g3.O(true);
        } else if (i2 == 4) {
            kk1Var.m0.presentFragment(new ph1(j));
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        this.a.m0.presentFragment(new pdc(6, null));
    }
}
