package defpackage;

import android.view.View;
import java.io.Serializable;
public final class tl1 implements o3b, we, iyc {
    public final pm1 a;

    public tl1(pm1 pm1Var) {
        this.a = pm1Var;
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
        pm1 pm1Var = this.a;
        ul1 ul1Var = pm1Var.v1;
        int i = pm1Var.r0;
        long j = pm1Var.s0;
        int i2 = ((htc) obj).d;
        if (i2 == 1) {
            if (pm1Var.u0 < pq7.v1(i).r4.i2.f()) {
                if (pm1Var.t0 != null) {
                    llb llbVar = pm1Var.p0;
                    rh6 rh6Var = new rh6(30, pm1Var.r0, pm1Var.q0, pm1Var.getContext(), llbVar);
                    rh6Var.o1(j);
                    rh6Var.m1(pm1Var.t0, true);
                    pq7.v1(i).H0().b(j, pm1Var.t0, new x0(pm1Var, rh6Var, (byte) 18));
                    return;
                }
                return;
            }
            pm1Var.m1 = !pm1Var.m1;
            cn.r(ul1Var);
            cn.h3(ul1Var, 1000L);
            pm1Var.a1.j3.O(true);
        } else if (i2 == 4) {
            pm1Var.p0.presentFragment(new rj1(j));
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        this.a.p0.presentFragment(new usc(6, null));
    }
}
