package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class kja extends hb {
    public final lja x;

    public kja(lja ljaVar, lja ljaVar2) {
        super(ljaVar2);
        this.x = ljaVar;
    }

    @Override
    public final boolean b() {
        zja zjaVar = this.x.A0;
        if (!zjaVar.I && zjaVar.P1) {
            return !zjaVar.j1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        lja ljaVar = this.x;
        zja zjaVar = ljaVar.A0;
        int i = zja.P2;
        for (int i2 = 0; i2 < zjaVar.b.getChildCount(); i2++) {
            View childAt = zjaVar.b.getChildAt(i2);
            if (childAt != zjaVar.m1 && childAt != zjaVar.r1 && childAt != zjaVar.J1[1] && childAt != zjaVar.t1 && childAt != zjaVar.i1 && childAt != zjaVar.T1 && childAt != zjaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        zia ziaVar = zjaVar.w1;
        zjaVar.k2 = f;
        int i3 = ljaVar.v0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = ljaVar.w0;
            zjaVar.g2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            ziaVar.setTranslationY(f4);
            if (z) {
                zjaVar.x1.setTranslationY(f4);
            } else {
                zjaVar.x1.setTranslationY(f4 + zjaVar.w1.getPaddingTop());
            }
        } else {
            int i5 = ljaVar.x0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = ljaVar.y0;
                zjaVar.g2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    ziaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    ziaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        zjaVar.w1.setTopGlowOffset((int) (zjaVar.g2 + zjaVar.k2));
        zjaVar.h1.setTranslationY(zjaVar.g2 + zjaVar.k2);
        zjaVar.H1.setTranslationY(zjaVar.g2 + zjaVar.k2);
        zjaVar.i1.invalidate();
        zjaVar.D0 = zjaVar.k2;
        zjaVar.c.invalidate();
        zjaVar.O0();
        ljaVar.invalidate();
    }

    @Override
    public final void f() {
        zja zjaVar = this.x.A0;
        eja ejaVar = zjaVar.j1;
        if (ejaVar == null || !ejaVar.o()) {
            Typeface typeface = pl.a;
        }
        zjaVar.i2 = false;
        int i = zjaVar.g2;
        zjaVar.h2 = i;
        zjaVar.w1.setTopGlowOffset(i);
        zjaVar.h1.setTranslationY(zjaVar.g2);
        zjaVar.H1.setTranslationY(zjaVar.g2);
        zjaVar.w1.setTranslationY(0.0f);
        zjaVar.x1.setTranslationY(0.0f);
        zjaVar.O0();
    }

    @Override
    public final void g(boolean z) {
        lja ljaVar = this.x;
        zja zjaVar = ljaVar.A0;
        int i = zjaVar.h2;
        int i2 = zjaVar.g2;
        if (i != i2) {
            ljaVar.v0 = i;
            ljaVar.w0 = i2;
            zjaVar.i2 = true;
            zjaVar.g2 = i;
            i2 = i;
        } else {
            ljaVar.v0 = -1;
            i = -1;
        }
        int i3 = ljaVar.t0;
        int i4 = ljaVar.u0;
        if (i3 != i4) {
            ljaVar.x0 = 0;
            ljaVar.y0 = 0;
            zjaVar.i2 = true;
            int i5 = i3 - i4;
            if (!z) {
                ljaVar.y0 = 0 - i5;
                i = ljaVar.w0;
            } else {
                ljaVar.y0 = i5;
            }
            zjaVar.g2 = i;
            i2 = i;
        } else {
            ljaVar.x0 = -1;
        }
        zjaVar.w1.setTopGlowOffset((int) (zjaVar.k2 + i2));
        zjaVar.h1.setTranslationY(zjaVar.k2 + zjaVar.g2);
        zjaVar.H1.setTranslationY(zjaVar.k2 + zjaVar.g2);
        ljaVar.invalidate();
    }
}
