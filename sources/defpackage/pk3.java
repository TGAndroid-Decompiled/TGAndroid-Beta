package defpackage;

import java.util.ArrayList;
public final class pk3 implements qk, feb {
    public final jl3 a;

    public pk3(jl3 jl3Var) {
        this.a = jl3Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        jl3 jl3Var = this.a;
        ArrayList arrayList = jl3Var.N2;
        jl3Var.P2 = i;
        jl3Var.Q2 = i2;
        jl3Var.R2 = false;
        if (jl3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(vi7.a(((Long) jl3Var.N2.get(i3)).longValue(), 0L));
            }
            jl3Var.H2.t(jl3Var, arrayList2, jl3Var.G1.getFieldText(), false, z, i, i2, null);
        }
    }

    @Override
    public final jeb a(long j) {
        ii3 ii3Var;
        bk3 bk3Var = this.a.I0;
        if (bk3Var != null) {
            ii3Var = bk3Var.e(j);
        } else {
            ii3Var = null;
        }
        return jeb.c(ii3Var);
    }

    @Override
    public final void b(long j, ys9 ys9Var) {
        jl3 jl3Var = this.a;
        if (jl3Var.I0 != null) {
            jl3Var.Z4(false, true);
            jl3Var.U = true;
            jl3Var.fragmentView.invalidate();
            if (j != 0 && j != jl3Var.getUserConfig().e()) {
                jl3Var.I0.k(j);
            } else {
                jl3Var.I0.W.g1(0, 0);
            }
            jl3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, ys9Var, (byte) 2));
            return;
        }
        ys9Var.run();
    }
}
