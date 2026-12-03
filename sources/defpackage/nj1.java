package defpackage;

import android.view.View;
import java.io.Serializable;
public final class nj1 implements iqa, md, nic {
    public final jk1 a;

    public nj1(jk1 jk1Var) {
        this.a = jk1Var;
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
        jk1 jk1Var = this.a;
        oj1 oj1Var = jk1Var.s1;
        int i = jk1Var.o0;
        long j = jk1Var.p0;
        int i2 = ((bec) obj).d;
        if (i2 == 1) {
            if (jk1Var.r0 < yg7.s1(i).l4.d2.f()) {
                if (jk1Var.q0 != null) {
                    o7b o7bVar = jk1Var.m0;
                    i86 i86Var = new i86(30, jk1Var.o0, jk1Var.n0, jk1Var.getContext(), o7bVar);
                    i86Var.n1(j);
                    i86Var.l1(jk1Var.q0, true);
                    yg7.s1(i).G0().b(j, jk1Var.q0, new y0(jk1Var, i86Var, (byte) 16));
                    return;
                }
                return;
            }
            jk1Var.j1 = !jk1Var.j1;
            ol.r(oj1Var);
            ol.e3(oj1Var, 1000L);
            jk1Var.X0.g3.O(true);
        } else if (i2 == 4) {
            jk1Var.m0.presentFragment(new oh1(j));
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        this.a.m0.presentFragment(new odc(6, null));
    }
}
