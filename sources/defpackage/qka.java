package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class qka extends hb {
    public final rka x;

    public qka(rka rkaVar, rka rkaVar2) {
        super(rkaVar2);
        this.x = rkaVar;
    }

    @Override
    public final boolean b() {
        fla flaVar = this.x.A0;
        if (!flaVar.I && flaVar.P1) {
            return !flaVar.j1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        rka rkaVar = this.x;
        fla flaVar = rkaVar.A0;
        int i = fla.P2;
        for (int i2 = 0; i2 < flaVar.b.getChildCount(); i2++) {
            View childAt = flaVar.b.getChildAt(i2);
            if (childAt != flaVar.m1 && childAt != flaVar.r1 && childAt != flaVar.J1[1] && childAt != flaVar.t1 && childAt != flaVar.i1 && childAt != flaVar.T1 && childAt != flaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        gka gkaVar = flaVar.w1;
        flaVar.k2 = f;
        int i3 = rkaVar.v0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = rkaVar.w0;
            flaVar.g2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            gkaVar.setTranslationY(f4);
            if (z) {
                flaVar.x1.setTranslationY(f4);
            } else {
                flaVar.x1.setTranslationY(f4 + flaVar.w1.getPaddingTop());
            }
        } else {
            int i5 = rkaVar.x0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = rkaVar.y0;
                flaVar.g2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    gkaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    gkaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        flaVar.w1.setTopGlowOffset((int) (flaVar.g2 + flaVar.k2));
        flaVar.h1.setTranslationY(flaVar.g2 + flaVar.k2);
        flaVar.H1.setTranslationY(flaVar.g2 + flaVar.k2);
        flaVar.i1.invalidate();
        flaVar.D0 = flaVar.k2;
        flaVar.c.invalidate();
        flaVar.O0();
        rkaVar.invalidate();
    }

    @Override
    public final void f() {
        fla flaVar = this.x.A0;
        kka kkaVar = flaVar.j1;
        if (kkaVar == null || !kkaVar.o()) {
            Typeface typeface = pl.a;
        }
        flaVar.i2 = false;
        int i = flaVar.g2;
        flaVar.h2 = i;
        flaVar.w1.setTopGlowOffset(i);
        flaVar.h1.setTranslationY(flaVar.g2);
        flaVar.H1.setTranslationY(flaVar.g2);
        flaVar.w1.setTranslationY(0.0f);
        flaVar.x1.setTranslationY(0.0f);
        flaVar.O0();
    }

    @Override
    public final void g(boolean z) {
        rka rkaVar = this.x;
        fla flaVar = rkaVar.A0;
        int i = flaVar.h2;
        int i2 = flaVar.g2;
        if (i != i2) {
            rkaVar.v0 = i;
            rkaVar.w0 = i2;
            flaVar.i2 = true;
            flaVar.g2 = i;
            i2 = i;
        } else {
            rkaVar.v0 = -1;
            i = -1;
        }
        int i3 = rkaVar.t0;
        int i4 = rkaVar.u0;
        if (i3 != i4) {
            rkaVar.x0 = 0;
            rkaVar.y0 = 0;
            flaVar.i2 = true;
            int i5 = i3 - i4;
            if (!z) {
                rkaVar.y0 = 0 - i5;
                i = rkaVar.w0;
            } else {
                rkaVar.y0 = i5;
            }
            flaVar.g2 = i;
            i2 = i;
        } else {
            rkaVar.x0 = -1;
        }
        flaVar.w1.setTopGlowOffset((int) (flaVar.k2 + i2));
        flaVar.h1.setTranslationY(flaVar.k2 + flaVar.g2);
        flaVar.H1.setTranslationY(flaVar.k2 + flaVar.g2);
        rkaVar.invalidate();
    }
}
