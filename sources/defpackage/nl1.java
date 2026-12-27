package defpackage;

import android.view.View;
import java.io.Serializable;
public final class nl1 implements g3b, ve, ohe {
    public final jm1 a;

    public nl1(jm1 jm1Var) {
        this.a = jm1Var;
    }

    @Override
    public final int b() {
        return this.a.U0;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        jm1 jm1Var = this.a;
        ol1 ol1Var = jm1Var.v1;
        int i = jm1Var.r0;
        long j = jm1Var.s0;
        int i2 = ((lce) obj).d;
        if (i2 == 1) {
            if (jm1Var.u0 < kq7.w1(i).r4.k2.f()) {
                if (jm1Var.t0 != null) {
                    elb elbVar = jm1Var.p0;
                    kh6 kh6Var = new kh6(30, jm1Var.r0, jm1Var.q0, jm1Var.getContext(), elbVar);
                    kh6Var.o1(j);
                    kh6Var.m1(jm1Var.t0, true);
                    kq7.w1(i).I0().b(j, jm1Var.t0, new x0(jm1Var, kh6Var, (byte) 18));
                    return;
                }
                return;
            }
            jm1Var.m1 = !jm1Var.m1;
            an.r(ol1Var);
            an.i3(ol1Var, 1000L);
            jm1Var.a1.j3.O(true);
        } else if (i2 == 4) {
            jm1Var.p0.presentFragment(new lj1(j));
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        this.a.p0.presentFragment(new ybe(6, null));
    }
}
