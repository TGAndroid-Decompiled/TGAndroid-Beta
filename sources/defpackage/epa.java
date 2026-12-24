package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class epa extends kb {
    public final fpa x;

    public epa(fpa fpaVar, fpa fpaVar2) {
        super(fpaVar2);
        this.x = fpaVar;
    }

    @Override
    public final boolean b() {
        tpa tpaVar = this.x.h0;
        if (!tpaVar.I && tpaVar.P1) {
            return !tpaVar.j1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        fpa fpaVar = this.x;
        tpa tpaVar = fpaVar.h0;
        int i = tpa.P2;
        for (int i2 = 0; i2 < tpaVar.b.getChildCount(); i2++) {
            View childAt = tpaVar.b.getChildAt(i2);
            if (childAt != tpaVar.m1 && childAt != tpaVar.r1 && childAt != tpaVar.J1[1] && childAt != tpaVar.t1 && childAt != tpaVar.i1 && childAt != tpaVar.T1 && childAt != tpaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        uoa uoaVar = tpaVar.w1;
        tpaVar.k2 = f;
        int i3 = fpaVar.c0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = fpaVar.d0;
            tpaVar.g2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            uoaVar.setTranslationY(f4);
            if (z) {
                tpaVar.x1.setTranslationY(f4);
            } else {
                tpaVar.x1.setTranslationY(f4 + tpaVar.w1.getPaddingTop());
            }
        } else {
            int i5 = fpaVar.e0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = fpaVar.f0;
                tpaVar.g2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    uoaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    uoaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        tpaVar.w1.setTopGlowOffset((int) (tpaVar.g2 + tpaVar.k2));
        tpaVar.h1.setTranslationY(tpaVar.g2 + tpaVar.k2);
        tpaVar.H1.setTranslationY(tpaVar.g2 + tpaVar.k2);
        tpaVar.i1.invalidate();
        tpaVar.D0 = tpaVar.k2;
        tpaVar.c.invalidate();
        tpaVar.P0();
        fpaVar.invalidate();
    }

    @Override
    public final void f() {
        tpa tpaVar = this.x.h0;
        yoa yoaVar = tpaVar.j1;
        if (yoaVar == null || !yoaVar.o()) {
            Typeface typeface = bm.a;
        }
        tpaVar.i2 = false;
        int i = tpaVar.g2;
        tpaVar.h2 = i;
        tpaVar.w1.setTopGlowOffset(i);
        tpaVar.h1.setTranslationY(tpaVar.g2);
        tpaVar.H1.setTranslationY(tpaVar.g2);
        tpaVar.w1.setTranslationY(0.0f);
        tpaVar.x1.setTranslationY(0.0f);
        tpaVar.P0();
    }

    @Override
    public final void g(boolean z) {
        fpa fpaVar = this.x;
        tpa tpaVar = fpaVar.h0;
        int i = tpaVar.h2;
        int i2 = tpaVar.g2;
        if (i != i2) {
            fpaVar.c0 = i;
            fpaVar.d0 = i2;
            tpaVar.i2 = true;
            tpaVar.g2 = i;
            i2 = i;
        } else {
            fpaVar.c0 = -1;
            i = -1;
        }
        int i3 = fpaVar.a0;
        int i4 = fpaVar.b0;
        if (i3 != i4) {
            fpaVar.e0 = 0;
            fpaVar.f0 = 0;
            tpaVar.i2 = true;
            int i5 = i3 - i4;
            if (!z) {
                fpaVar.f0 = 0 - i5;
                i = fpaVar.d0;
            } else {
                fpaVar.f0 = i5;
            }
            tpaVar.g2 = i;
            i2 = i;
        } else {
            fpaVar.e0 = -1;
        }
        tpaVar.w1.setTopGlowOffset((int) (tpaVar.k2 + i2));
        tpaVar.h1.setTranslationY(tpaVar.k2 + tpaVar.g2);
        tpaVar.H1.setTranslationY(tpaVar.k2 + tpaVar.g2);
        fpaVar.invalidate();
    }
}
