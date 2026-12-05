package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class rf2 implements kwb {
    public boolean a = false;
    public final eg2 b;

    public rf2(eg2 eg2Var) {
        this.b = eg2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        eg2 eg2Var = this.b;
        cg2 cg2Var = eg2Var.m1;
        if (f == 0.0f && !this.a) {
            if (cg2Var != null && (arrayList = cg2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((dg2) obj).c = eg2Var.C1 ? 1 : 0;
                }
            }
            if (!eg2Var.E1) {
                for (int i2 = 0; i2 < cg2Var.b(); i2++) {
                    ((dg2) cg2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        u89 u89Var = eg2Var.u1;
        int i3 = lvb.Fi;
        int v0 = lvb.v0(i3, eg2Var.H0);
        eg2Var.Z1 = v0;
        u89Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        eg2Var.t0(lvb.v0(lvb.a7, eg2Var.H0));
        if (eg2Var.E1) {
            for (int i4 = 0; i4 < cg2Var.b(); i4++) {
                ((dg2) cg2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            eg2Var.E1 = false;
            this.a = false;
        }
        eg2Var.O0();
        fu fuVar = eg2Var.O1;
        if (fuVar != null) {
            int M = pl.M(0.0f);
            int v02 = lvb.v0(lvb.d6, eg2Var.H0);
            int o = mo2.o(lvb.v0(i3, eg2Var.H0), 76);
            fuVar.setBackground(lvb.i0(M, M, M, M, v02, o, o));
        }
        vn vnVar = eg2Var.P1;
        if (vnVar != null) {
            vnVar.setTextColor(lvb.v0(i3, eg2Var.H0));
        }
        int v03 = lvb.v0(lvb.h5, eg2Var.H0);
        eg2Var.a2 = v03;
        eg2Var.o0(v03);
    }

    @Override
    public final void b() {
        this.b.C0();
    }
}
