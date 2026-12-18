package defpackage;

import android.view.View;
import java.io.Serializable;
public final class uk1 implements a2b, wd, wvc {
    public final rl1 a;

    public uk1(rl1 rl1Var) {
        this.a = rl1Var;
    }

    @Override
    public final int b() {
        return this.a.U0;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        rl1 rl1Var = this.a;
        vk1 vk1Var = rl1Var.v1;
        int i = rl1Var.r0;
        long j = rl1Var.s0;
        int i2 = ((zqc) obj).d;
        if (i2 == 1) {
            if (rl1Var.u0 < ep7.s1(i).q4.d2.f()) {
                if (rl1Var.t0 != null) {
                    njb njbVar = rl1Var.p0;
                    ig6 ig6Var = new ig6(30, rl1Var.r0, rl1Var.q0, rl1Var.getContext(), njbVar);
                    ig6Var.n1(j);
                    ig6Var.l1(rl1Var.t0, true);
                    ep7.s1(i).G0().b(j, rl1Var.t0, new x0(rl1Var, ig6Var, (byte) 17));
                    return;
                }
                return;
            }
            rl1Var.m1 = !rl1Var.m1;
            cm.r(vk1Var);
            cm.g3(vk1Var, 1000L);
            rl1Var.a1.k3.O(true);
        } else if (i2 == 4) {
            rl1Var.p0.presentFragment(new ti1(j));
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        this.a.p0.presentFragment(new mqc(6, null));
    }
}
