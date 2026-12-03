package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class sf2 implements vub {
    public boolean a = false;
    public final fg2 b;

    public sf2(fg2 fg2Var) {
        this.b = fg2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        fg2 fg2Var = this.b;
        dg2 dg2Var = fg2Var.m1;
        if (f == 0.0f && !this.a) {
            if (dg2Var != null && (arrayList = dg2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((eg2) obj).c = fg2Var.C1 ? 1 : 0;
                }
            }
            if (!fg2Var.E1) {
                for (int i2 = 0; i2 < dg2Var.b(); i2++) {
                    ((eg2) dg2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        l79 l79Var = fg2Var.u1;
        int i3 = wtb.Fi;
        int v0 = wtb.v0(i3, fg2Var.H0);
        fg2Var.Z1 = v0;
        l79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        fg2Var.t0(wtb.v0(wtb.a7, fg2Var.H0));
        if (fg2Var.E1) {
            for (int i4 = 0; i4 < dg2Var.b(); i4++) {
                ((eg2) dg2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            fg2Var.E1 = false;
            this.a = false;
        }
        fg2Var.O0();
        fu fuVar = fg2Var.O1;
        if (fuVar != null) {
            int M = pl.M(0.0f);
            int v02 = wtb.v0(wtb.d6, fg2Var.H0);
            int o = mo2.o(wtb.v0(i3, fg2Var.H0), 76);
            fuVar.setBackground(wtb.i0(M, M, M, M, v02, o, o));
        }
        vn vnVar = fg2Var.P1;
        if (vnVar != null) {
            vnVar.setTextColor(wtb.v0(i3, fg2Var.H0));
        }
        int v03 = wtb.v0(wtb.h5, fg2Var.H0);
        fg2Var.a2 = v03;
        fg2Var.o0(v03);
    }

    @Override
    public final void b() {
        this.b.C0();
    }
}
