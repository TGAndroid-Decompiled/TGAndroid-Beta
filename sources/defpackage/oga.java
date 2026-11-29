package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class oga extends hb {
    public final pga x;

    public oga(pga pgaVar, pga pgaVar2) {
        super(pgaVar2);
        this.x = pgaVar;
    }

    @Override
    public final boolean b() {
        dha dhaVar = this.x.w0;
        if (!dhaVar.J && dhaVar.T1) {
            return !dhaVar.n1.m();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        pga pgaVar = this.x;
        dha dhaVar = pgaVar.w0;
        int i = dha.T2;
        for (int i2 = 0; i2 < dhaVar.b.getChildCount(); i2++) {
            View childAt = dhaVar.b.getChildAt(i2);
            if (childAt != dhaVar.q1 && childAt != dhaVar.v1 && childAt != dhaVar.N1[1] && childAt != dhaVar.x1 && childAt != dhaVar.m1 && childAt != dhaVar.X1 && childAt != dhaVar.p1) {
                childAt.setTranslationY(f);
            }
        }
        ega egaVar = dhaVar.A1;
        dhaVar.o2 = f;
        int i3 = pgaVar.r0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = pgaVar.s0;
            dhaVar.k2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            egaVar.setTranslationY(f4);
            if (z) {
                dhaVar.B1.setTranslationY(f4);
            } else {
                dhaVar.B1.setTranslationY(f4 + dhaVar.A1.getPaddingTop());
            }
        } else {
            int i5 = pgaVar.t0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = pgaVar.u0;
                dhaVar.k2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    egaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    egaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        dhaVar.A1.setTopGlowOffset((int) (dhaVar.k2 + dhaVar.o2));
        dhaVar.l1.setTranslationY(dhaVar.k2 + dhaVar.o2);
        dhaVar.L1.setTranslationY(dhaVar.k2 + dhaVar.o2);
        dhaVar.m1.invalidate();
        dhaVar.F0 = dhaVar.o2;
        dhaVar.c.invalidate();
        dhaVar.U0();
        pgaVar.invalidate();
    }

    @Override
    public final void f() {
        dha dhaVar = this.x.w0;
        iga igaVar = dhaVar.n1;
        if (igaVar == null || !igaVar.m()) {
            Typeface typeface = hm.a;
        }
        dhaVar.m2 = false;
        int i = dhaVar.k2;
        dhaVar.l2 = i;
        dhaVar.A1.setTopGlowOffset(i);
        dhaVar.l1.setTranslationY(dhaVar.k2);
        dhaVar.L1.setTranslationY(dhaVar.k2);
        dhaVar.A1.setTranslationY(0.0f);
        dhaVar.B1.setTranslationY(0.0f);
        dhaVar.U0();
    }

    @Override
    public final void g(int i, boolean z) {
        pga pgaVar = this.x;
        dha dhaVar = pgaVar.w0;
        int i2 = dhaVar.l2;
        int i3 = dhaVar.k2;
        if (i2 != i3) {
            pgaVar.r0 = i2;
            pgaVar.s0 = i3;
            dhaVar.m2 = true;
            dhaVar.k2 = i2;
            i3 = i2;
        } else {
            pgaVar.r0 = -1;
            i2 = -1;
        }
        int i4 = pgaVar.p0;
        int i5 = pgaVar.q0;
        if (i4 != i5) {
            pgaVar.t0 = 0;
            pgaVar.u0 = 0;
            dhaVar.m2 = true;
            int i6 = i4 - i5;
            if (!z) {
                pgaVar.u0 = 0 - i6;
                i2 = pgaVar.s0;
            } else {
                pgaVar.u0 = i6;
            }
            dhaVar.k2 = i2;
            i3 = i2;
        } else {
            pgaVar.t0 = -1;
        }
        dhaVar.A1.setTopGlowOffset((int) (dhaVar.o2 + i3));
        dhaVar.l1.setTranslationY(dhaVar.o2 + dhaVar.k2);
        dhaVar.L1.setTranslationY(dhaVar.o2 + dhaVar.k2);
        pgaVar.invalidate();
    }
}
