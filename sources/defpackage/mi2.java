package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class mi2 implements g8c {
    public boolean a = false;
    public final aj2 b;

    public mi2(aj2 aj2Var) {
        this.b = aj2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        aj2 aj2Var = this.b;
        yi2 yi2Var = aj2Var.p1;
        if (f == 0.0f && !this.a) {
            if (yi2Var != null && (arrayList = yi2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((zi2) obj).c = aj2Var.F1 ? 1 : 0;
                }
            }
            if (!aj2Var.H1) {
                for (int i2 = 0; i2 < yi2Var.b(); i2++) {
                    ((zi2) yi2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        vi9 vi9Var = aj2Var.x1;
        int i3 = d7c.xi;
        int u0 = d7c.u0(i3, aj2Var.K0);
        aj2Var.c2 = u0;
        vi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        aj2Var.t0(d7c.u0(d7c.U6, aj2Var.K0));
        if (aj2Var.H1) {
            for (int i4 = 0; i4 < yi2Var.b(); i4++) {
                ((zi2) yi2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            aj2Var.H1 = false;
            this.a = false;
        }
        aj2Var.P0();
        xfa xfaVar = aj2Var.R1;
        if (xfaVar != null) {
            int M = cn.M(0.0f);
            int u02 = d7c.u0(d7c.X5, aj2Var.K0);
            int p = mr2.p(d7c.u0(i3, aj2Var.K0), 76);
            xfaVar.setBackground(d7c.h0(M, M, M, M, u02, p, p));
        }
        kp kpVar = aj2Var.S1;
        if (kpVar != null) {
            kpVar.setTextColor(d7c.u0(i3, aj2Var.K0));
        }
        int u03 = d7c.u0(d7c.b5, aj2Var.K0);
        aj2Var.d2 = u03;
        aj2Var.o0(u03);
    }

    @Override
    public final void b() {
        this.b.D0();
    }
}
