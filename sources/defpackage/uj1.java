package defpackage;

import android.view.View;
import java.io.Serializable;
public final class uj1 implements te, wjf, jna {
    public final gk1 a;

    public uj1(gk1 gk1Var) {
        this.a = gk1Var;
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
        gk1 gk1Var = this.a;
        mj1 mj1Var = gk1Var.v1;
        int i = gk1Var.r0;
        long j = gk1Var.s0;
        int i2 = ((aff) obj).d;
        if (i2 == 1) {
            if (gk1Var.u0 < gg7.w1(i).r4.l2.f()) {
                if (gk1Var.t0 != null) {
                    t4b t4bVar = gk1Var.p0;
                    z76 z76Var = new z76(30, gk1Var.r0, gk1Var.q0, gk1Var.getContext(), t4bVar);
                    z76Var.o1(j);
                    z76Var.m1(gk1Var.t0, true);
                    gg7.w1(i).I0().G(j, gk1Var.t0, new x0(gk1Var, z76Var, (byte) 18));
                    return;
                }
                return;
            }
            gk1Var.m1 = !gk1Var.m1;
            pm.r(mj1Var);
            pm.i3(mj1Var, 1000L);
            gk1Var.a1.j3.O(true);
        } else if (i2 == 4) {
            gk1Var.p0.presentFragment(new mh1(j));
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        this.a.p0.presentFragment(new nef(6, null));
    }
}
