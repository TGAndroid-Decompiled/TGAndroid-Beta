package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class ena extends kb {
    public final fna x;

    public ena(fna fnaVar, fna fnaVar2) {
        super(fnaVar2);
        this.x = fnaVar;
    }

    @Override
    public final boolean b() {
        una unaVar = this.x.h0;
        if (!unaVar.I && unaVar.P1) {
            return !unaVar.j1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        fna fnaVar = this.x;
        una unaVar = fnaVar.h0;
        int i = una.P2;
        for (int i2 = 0; i2 < unaVar.b.getChildCount(); i2++) {
            View childAt = unaVar.b.getChildAt(i2);
            if (childAt != unaVar.m1 && childAt != unaVar.r1 && childAt != unaVar.J1[1] && childAt != unaVar.t1 && childAt != unaVar.i1 && childAt != unaVar.T1 && childAt != unaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        uma umaVar = unaVar.w1;
        unaVar.k2 = f;
        int i3 = fnaVar.c0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = fnaVar.d0;
            unaVar.g2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            umaVar.setTranslationY(f4);
            if (z) {
                unaVar.x1.setTranslationY(f4);
            } else {
                unaVar.x1.setTranslationY(f4 + unaVar.w1.getPaddingTop());
            }
        } else {
            int i5 = fnaVar.e0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = fnaVar.f0;
                unaVar.g2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    umaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    umaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        unaVar.w1.setTopGlowOffset((int) (unaVar.g2 + unaVar.k2));
        unaVar.h1.setTranslationY(unaVar.g2 + unaVar.k2);
        unaVar.H1.setTranslationY(unaVar.g2 + unaVar.k2);
        unaVar.i1.invalidate();
        unaVar.D0 = unaVar.k2;
        unaVar.c.invalidate();
        unaVar.O0();
        fnaVar.invalidate();
    }

    @Override
    public final void f() {
        una unaVar = this.x.h0;
        yma ymaVar = unaVar.j1;
        if (ymaVar == null || !ymaVar.o()) {
            Typeface typeface = bm.a;
        }
        unaVar.i2 = false;
        int i = unaVar.g2;
        unaVar.h2 = i;
        unaVar.w1.setTopGlowOffset(i);
        unaVar.h1.setTranslationY(unaVar.g2);
        unaVar.H1.setTranslationY(unaVar.g2);
        unaVar.w1.setTranslationY(0.0f);
        unaVar.x1.setTranslationY(0.0f);
        unaVar.O0();
    }

    @Override
    public final void g(boolean z) {
        fna fnaVar = this.x;
        una unaVar = fnaVar.h0;
        int i = unaVar.h2;
        int i2 = unaVar.g2;
        if (i != i2) {
            fnaVar.c0 = i;
            fnaVar.d0 = i2;
            unaVar.i2 = true;
            unaVar.g2 = i;
            i2 = i;
        } else {
            fnaVar.c0 = -1;
            i = -1;
        }
        int i3 = fnaVar.a0;
        int i4 = fnaVar.b0;
        if (i3 != i4) {
            fnaVar.e0 = 0;
            fnaVar.f0 = 0;
            unaVar.i2 = true;
            int i5 = i3 - i4;
            if (!z) {
                fnaVar.f0 = 0 - i5;
                i = fnaVar.d0;
            } else {
                fnaVar.f0 = i5;
            }
            unaVar.g2 = i;
            i2 = i;
        } else {
            fnaVar.e0 = -1;
        }
        unaVar.w1.setTopGlowOffset((int) (unaVar.k2 + i2));
        unaVar.h1.setTranslationY(unaVar.k2 + unaVar.g2);
        unaVar.H1.setTranslationY(unaVar.k2 + unaVar.g2);
        fnaVar.invalidate();
    }
}
