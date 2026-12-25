package defpackage;

import android.view.View;
import java.io.Serializable;
public final class rl1 implements o2b, we, axc {
    public final nm1 a;

    public rl1(nm1 nm1Var) {
        this.a = nm1Var;
    }

    @Override
    public final int b() {
        return this.a.U0;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        nm1 nm1Var = this.a;
        sl1 sl1Var = nm1Var.v1;
        int i = nm1Var.r0;
        long j = nm1Var.s0;
        int i2 = ((yrc) obj).d;
        if (i2 == 1) {
            if (nm1Var.u0 < cq7.w1(i).r4.i2.f()) {
                if (nm1Var.t0 != null) {
                    mkb mkbVar = nm1Var.p0;
                    ph6 ph6Var = new ph6(30, nm1Var.r0, nm1Var.q0, nm1Var.getContext(), mkbVar);
                    ph6Var.o1(j);
                    ph6Var.m1(nm1Var.t0, true);
                    cq7.w1(i).I0().b(j, nm1Var.t0, new x0(nm1Var, ph6Var, (byte) 18));
                    return;
                }
                return;
            }
            nm1Var.m1 = !nm1Var.m1;
            cn.r(sl1Var);
            cn.h3(sl1Var, 1000L);
            nm1Var.a1.j3.O(true);
        } else if (i2 == 4) {
            nm1Var.p0.presentFragment(new pj1(j));
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        this.a.p0.presentFragment(new lrc(6, null));
    }
}
