package defpackage;

import android.view.View;
import java.io.Serializable;
public final class dk1 implements bua, re, sbf {
    public final zk1 a;

    public dk1(zk1 zk1Var) {
        this.a = zk1Var;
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
        zk1 zk1Var = this.a;
        ek1 ek1Var = zk1Var.v1;
        int i = zk1Var.r0;
        long j = zk1Var.s0;
        int i2 = ((v6f) obj).d;
        if (i2 == 1) {
            if (zk1Var.u0 < mk7.w1(i).r4.l2.f()) {
                if (zk1Var.t0 != null) {
                    sbb sbbVar = zk1Var.p0;
                    kb6 kb6Var = new kb6(30, zk1Var.r0, zk1Var.q0, zk1Var.getContext(), sbbVar);
                    kb6Var.o1(j);
                    kb6Var.m1(zk1Var.t0, true);
                    mk7.w1(i).I0().b(j, zk1Var.t0, new x0(zk1Var, kb6Var, (byte) 18));
                    return;
                }
                return;
            }
            zk1Var.m1 = !zk1Var.m1;
            nm.r(ek1Var);
            nm.i3(ek1Var, 1000L);
            zk1Var.a1.j3.O(true);
        } else if (i2 == 4) {
            zk1Var.p0.presentFragment(new bi1(j));
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.a.p0.presentFragment(new i6f(6, null));
    }
}
