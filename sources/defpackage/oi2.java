package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class oi2 implements o9c {
    public boolean a = false;
    public final cj2 b;

    public oi2(cj2 cj2Var) {
        this.b = cj2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        cj2 cj2Var = this.b;
        aj2 aj2Var = cj2Var.p1;
        if (f == 0.0f && !this.a) {
            if (aj2Var != null && (arrayList = aj2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((bj2) obj).c = cj2Var.F1 ? 1 : 0;
                }
            }
            if (!cj2Var.H1) {
                for (int i2 = 0; i2 < aj2Var.b(); i2++) {
                    ((bj2) aj2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        vj9 vj9Var = cj2Var.x1;
        int i3 = l8c.xi;
        int u0 = l8c.u0(i3, cj2Var.K0);
        cj2Var.c2 = u0;
        vj9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        cj2Var.t0(l8c.u0(l8c.U6, cj2Var.K0));
        if (cj2Var.H1) {
            for (int i4 = 0; i4 < aj2Var.b(); i4++) {
                ((bj2) aj2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            cj2Var.H1 = false;
            this.a = false;
        }
        cj2Var.P0();
        wga wgaVar = cj2Var.R1;
        if (wgaVar != null) {
            int M = cn.M(0.0f);
            int u02 = l8c.u0(l8c.X5, cj2Var.K0);
            int p = or2.p(l8c.u0(i3, cj2Var.K0), 76);
            wgaVar.setBackground(l8c.h0(M, M, M, M, u02, p, p));
        }
        kp kpVar = cj2Var.S1;
        if (kpVar != null) {
            kpVar.setTextColor(l8c.u0(i3, cj2Var.K0));
        }
        int u03 = l8c.u0(l8c.b5, cj2Var.K0);
        cj2Var.d2 = u03;
        cj2Var.o0(u03);
    }

    @Override
    public final void b() {
        this.b.D0();
    }
}
