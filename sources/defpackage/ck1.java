package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ck1 implements isa, re, b8f {
    public final yk1 a;

    public ck1(yk1 yk1Var) {
        this.a = yk1Var;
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
        yk1 yk1Var = this.a;
        dk1 dk1Var = yk1Var.v1;
        int i = yk1Var.r0;
        long j = yk1Var.s0;
        int i2 = ((d3f) obj).d;
        if (i2 == 1) {
            if (yk1Var.u0 < gj7.w1(i).r4.j2.f()) {
                if (yk1Var.t0 != null) {
                    z9b z9bVar = yk1Var.p0;
                    gb6 gb6Var = new gb6(30, yk1Var.r0, yk1Var.q0, yk1Var.getContext(), z9bVar);
                    gb6Var.o1(j);
                    gb6Var.m1(yk1Var.t0, true);
                    gj7.w1(i).I0().b(j, yk1Var.t0, new x0(yk1Var, gb6Var, (byte) 18));
                    return;
                }
                return;
            }
            yk1Var.m1 = !yk1Var.m1;
            nm.r(dk1Var);
            nm.i3(dk1Var, 1000L);
            yk1Var.a1.j3.O(true);
        } else if (i2 == 4) {
            yk1Var.p0.presentFragment(new ai1(j));
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.a.p0.presentFragment(new q2f(6, null));
    }
}
