package defpackage;

import android.view.View;
import java.io.Serializable;
public final class vj1 implements rsa, ud, vkc {
    public final sk1 a;

    public vj1(sk1 sk1Var) {
        this.a = sk1Var;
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
        sk1 sk1Var = this.a;
        wj1 wj1Var = sk1Var.s1;
        int i = sk1Var.o0;
        long j = sk1Var.p0;
        int i2 = ((ggc) obj).d;
        if (i2 == 1) {
            if (sk1Var.r0 < li7.s1(i).n4.d2.f()) {
                if (sk1Var.q0 != null) {
                    cab cabVar = sk1Var.m0;
                    da6 da6Var = new da6(30, sk1Var.o0, sk1Var.n0, sk1Var.getContext(), cabVar);
                    da6Var.n1(j);
                    da6Var.l1(sk1Var.q0, true);
                    li7.s1(i).G0().b(j, sk1Var.q0, new y0(sk1Var, da6Var, (byte) 17));
                    return;
                }
                return;
            }
            sk1Var.j1 = !sk1Var.j1;
            am.r(wj1Var);
            am.g3(wj1Var, 1000L);
            sk1Var.X0.h3.O(true);
        } else if (i2 == 4) {
            sk1Var.m0.presentFragment(new wh1(j));
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        this.a.m0.presentFragment(new tfc(6, null));
    }
}
