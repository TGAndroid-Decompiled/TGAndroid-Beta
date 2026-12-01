package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class ef2 implements bub {
    public boolean a = false;
    public final rf2 b;

    public ef2(rf2 rf2Var) {
        this.b = rf2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        rf2 rf2Var = this.b;
        pf2 pf2Var = rf2Var.m1;
        if (f == 0.0f && !this.a) {
            if (pf2Var != null && (arrayList = pf2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((qf2) obj).c = rf2Var.C1 ? 1 : 0;
                }
            }
            if (!rf2Var.E1) {
                for (int i2 = 0; i2 < pf2Var.b(); i2++) {
                    ((qf2) pf2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        r69 r69Var = rf2Var.u1;
        int i3 = ctb.Fi;
        int v0 = ctb.v0(i3, rf2Var.H0);
        rf2Var.Z1 = v0;
        r69Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        rf2Var.t0(ctb.v0(ctb.a7, rf2Var.H0));
        if (rf2Var.E1) {
            for (int i4 = 0; i4 < pf2Var.b(); i4++) {
                ((qf2) pf2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            rf2Var.E1 = false;
            this.a = false;
        }
        rf2Var.O0();
        rt rtVar = rf2Var.O1;
        if (rtVar != null) {
            int M = gl.M(0.0f);
            int v02 = ctb.v0(ctb.d6, rf2Var.H0);
            int o = yn2.o(ctb.v0(i3, rf2Var.H0), 76);
            rtVar.setBackground(ctb.i0(M, M, M, M, v02, o, o));
        }
        hn hnVar = rf2Var.P1;
        if (hnVar != null) {
            hnVar.setTextColor(ctb.v0(i3, rf2Var.H0));
        }
        int v03 = ctb.v0(ctb.h5, rf2Var.H0);
        rf2Var.a2 = v03;
        rf2Var.o0(v03);
    }

    @Override
    public final void b() {
        this.b.C0();
    }
}
