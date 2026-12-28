package defpackage;

import java.util.ArrayList;
public final class em3 implements ok, ojb {
    public final zm3 a;

    public em3(zm3 zm3Var) {
        this.a = zm3Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        zm3 zm3Var = this.a;
        ArrayList arrayList = zm3Var.N2;
        zm3Var.P2 = i;
        zm3Var.Q2 = i2;
        zm3Var.R2 = false;
        if (zm3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(wl7.a(((Long) zm3Var.N2.get(i3)).longValue(), 0L));
            }
            zm3Var.H2.t(zm3Var, arrayList2, zm3Var.G1.getFieldText(), false, z, i, i2, null);
        }
    }

    @Override
    public final sjb a(long j) {
        yj3 yj3Var;
        ql3 ql3Var = this.a.I0;
        if (ql3Var != null) {
            yj3Var = ql3Var.e(j);
        } else {
            yj3Var = null;
        }
        return sjb.c(yj3Var);
    }

    @Override
    public final void b(long j, vx9 vx9Var) {
        zm3 zm3Var = this.a;
        if (zm3Var.I0 != null) {
            zm3Var.Z4(false, true);
            zm3Var.U = true;
            zm3Var.fragmentView.invalidate();
            if (j != 0 && j != zm3Var.getUserConfig().e()) {
                zm3Var.I0.k(j);
            } else {
                zm3Var.I0.W.g1(0, 0);
            }
            zm3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, vx9Var, (byte) 2));
            return;
        }
        vx9Var.run();
    }
}
