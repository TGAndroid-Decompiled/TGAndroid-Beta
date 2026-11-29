package defpackage;

import android.view.View;
import java.io.Serializable;
public final class mj1 implements nna, fe, pfc {
    public final jk1 a;

    public mj1(jk1 jk1Var) {
        this.a = jk1Var;
    }

    @Override
    public final int b() {
        return this.a.R0;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        jk1 jk1Var = this.a;
        nj1 nj1Var = jk1Var.s1;
        int i = jk1Var.o0;
        long j = jk1Var.p0;
        int i2 = ((ebc) obj).d;
        if (i2 == 1) {
            if (jk1Var.r0 < ye7.t1(i).m4.b2.f()) {
                if (jk1Var.q0 != null) {
                    q4b q4bVar = jk1Var.m0;
                    j66 j66Var = new j66(30, jk1Var.o0, jk1Var.n0, jk1Var.getContext(), q4bVar);
                    j66Var.t1(j);
                    j66Var.r1(jk1Var.q0, true);
                    ye7.t1(i).H0().b(j, jk1Var.q0, new y0(jk1Var, j66Var, (byte) 17));
                    return;
                }
                return;
            }
            jk1Var.j1 = !jk1Var.j1;
            hm.r(nj1Var);
            hm.d3(nj1Var, 1000L);
            jk1Var.X0.g3.O(true);
        } else if (i2 == 4) {
            jk1Var.m0.presentFragment(new nh1(j));
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        this.a.m0.presentFragment(new rac(6, null));
    }
}
