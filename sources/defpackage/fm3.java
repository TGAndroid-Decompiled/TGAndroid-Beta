package defpackage;

import java.util.ArrayList;
public final class fm3 implements ok, jlb {
    public final an3 a;

    public fm3(an3 an3Var) {
        this.a = an3Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        an3 an3Var = this.a;
        ArrayList arrayList = an3Var.N2;
        an3Var.P2 = i;
        an3Var.Q2 = i2;
        an3Var.R2 = false;
        if (an3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(bn7.a(((Long) an3Var.N2.get(i3)).longValue(), 0L));
            }
            an3Var.H2.t(an3Var, arrayList2, an3Var.G1.getFieldText(), false, z, i, i2, null);
        }
    }

    @Override
    public final nlb a(long j) {
        zj3 zj3Var;
        rl3 rl3Var = this.a.I0;
        if (rl3Var != null) {
            zj3Var = rl3Var.e(j);
        } else {
            zj3Var = null;
        }
        return nlb.c(zj3Var);
    }

    @Override
    public final void b(long j, xy9 xy9Var) {
        an3 an3Var = this.a;
        if (an3Var.I0 != null) {
            an3Var.Z4(false, true);
            an3Var.U = true;
            an3Var.fragmentView.invalidate();
            if (j != 0 && j != an3Var.getUserConfig().e()) {
                an3Var.I0.k(j);
            } else {
                an3Var.I0.W.g1(0, 0);
            }
            an3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, xy9Var, (byte) 2));
            return;
        }
        xy9Var.run();
    }
}
