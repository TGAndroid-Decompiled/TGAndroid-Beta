package defpackage;

import android.view.View;
import java.io.Serializable;
public final class oi1 implements ena, ed, efc {
    public final kj1 a;

    public oi1(kj1 kj1Var) {
        this.a = kj1Var;
    }

    @Override
    public final int b() {
        return this.a.R0;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        kj1 kj1Var = this.a;
        pi1 pi1Var = kj1Var.s1;
        int i = kj1Var.o0;
        long j = kj1Var.p0;
        int i2 = ((tac) obj).d;
        if (i2 == 1) {
            if (kj1Var.r0 < ce7.s1(i).l4.b2.f()) {
                if (kj1Var.q0 != null) {
                    k4b k4bVar = kj1Var.m0;
                    o56 o56Var = new o56(30, kj1Var.o0, kj1Var.n0, kj1Var.getContext(), k4bVar);
                    o56Var.t1(j);
                    o56Var.r1(kj1Var.q0, true);
                    ce7.s1(i).G0().b(j, kj1Var.q0, new y0(kj1Var, o56Var, (byte) 16));
                    return;
                }
                return;
            }
            kj1Var.j1 = !kj1Var.j1;
            gl.r(pi1Var);
            gl.e3(pi1Var, 1000L);
            kj1Var.X0.g3.O(true);
        } else if (i2 == 4) {
            kj1Var.m0.presentFragment(new pg1(j));
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        this.a.m0.presentFragment(new gac(6, null));
    }
}
