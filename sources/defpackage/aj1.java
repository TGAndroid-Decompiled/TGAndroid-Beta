package defpackage;

import android.view.View;
import java.io.Serializable;
public final class aj1 implements ppa, ed, nhc {
    public final wj1 a;

    public aj1(wj1 wj1Var) {
        this.a = wj1Var;
    }

    @Override
    public final int b() {
        return this.a.R0;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        wj1 wj1Var = this.a;
        bj1 bj1Var = wj1Var.s1;
        int i = wj1Var.o0;
        long j = wj1Var.p0;
        int i2 = ((cdc) obj).d;
        if (i2 == 1) {
            if (wj1Var.r0 < fg7.s1(i).l4.c2.f()) {
                if (wj1Var.q0 != null) {
                    s6b s6bVar = wj1Var.m0;
                    o76 o76Var = new o76(30, wj1Var.o0, wj1Var.n0, wj1Var.getContext(), s6bVar);
                    o76Var.n1(j);
                    o76Var.l1(wj1Var.q0, true);
                    fg7.s1(i).G0().b(j, wj1Var.q0, new y0(wj1Var, o76Var, (byte) 16));
                    return;
                }
                return;
            }
            wj1Var.j1 = !wj1Var.j1;
            gl.r(bj1Var);
            gl.e3(bj1Var, 1000L);
            wj1Var.X0.g3.O(true);
        } else if (i2 == 4) {
            wj1Var.m0.presentFragment(new bh1(j));
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        this.a.m0.presentFragment(new pcc(6, null));
    }
}
