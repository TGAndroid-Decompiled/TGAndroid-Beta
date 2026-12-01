package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class qia extends gb {
    public final ria x;

    public qia(ria riaVar, ria riaVar2) {
        super(riaVar2);
        this.x = riaVar;
    }

    @Override
    public final boolean b() {
        fja fjaVar = this.x.w0;
        if (!fjaVar.I && fjaVar.P1) {
            return !fjaVar.j1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        ria riaVar = this.x;
        fja fjaVar = riaVar.w0;
        int i = fja.P2;
        for (int i2 = 0; i2 < fjaVar.b.getChildCount(); i2++) {
            View childAt = fjaVar.b.getChildAt(i2);
            if (childAt != fjaVar.m1 && childAt != fjaVar.r1 && childAt != fjaVar.J1[1] && childAt != fjaVar.t1 && childAt != fjaVar.i1 && childAt != fjaVar.T1 && childAt != fjaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        fia fiaVar = fjaVar.w1;
        fjaVar.k2 = f;
        int i3 = riaVar.r0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = riaVar.s0;
            fjaVar.g2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            fiaVar.setTranslationY(f4);
            if (z) {
                fjaVar.x1.setTranslationY(f4);
            } else {
                fjaVar.x1.setTranslationY(f4 + fjaVar.w1.getPaddingTop());
            }
        } else {
            int i5 = riaVar.t0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = riaVar.u0;
                fjaVar.g2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    fiaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    fiaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        fjaVar.w1.setTopGlowOffset((int) (fjaVar.g2 + fjaVar.k2));
        fjaVar.h1.setTranslationY(fjaVar.g2 + fjaVar.k2);
        fjaVar.H1.setTranslationY(fjaVar.g2 + fjaVar.k2);
        fjaVar.i1.invalidate();
        fjaVar.D0 = fjaVar.k2;
        fjaVar.c.invalidate();
        fjaVar.O0();
        riaVar.invalidate();
    }

    @Override
    public final void f() {
        fja fjaVar = this.x.w0;
        kia kiaVar = fjaVar.j1;
        if (kiaVar == null || !kiaVar.o()) {
            Typeface typeface = gl.a;
        }
        fjaVar.i2 = false;
        int i = fjaVar.g2;
        fjaVar.h2 = i;
        fjaVar.w1.setTopGlowOffset(i);
        fjaVar.h1.setTranslationY(fjaVar.g2);
        fjaVar.H1.setTranslationY(fjaVar.g2);
        fjaVar.w1.setTranslationY(0.0f);
        fjaVar.x1.setTranslationY(0.0f);
        fjaVar.O0();
    }

    @Override
    public final void g(boolean z) {
        ria riaVar = this.x;
        fja fjaVar = riaVar.w0;
        int i = fjaVar.h2;
        int i2 = fjaVar.g2;
        if (i != i2) {
            riaVar.r0 = i;
            riaVar.s0 = i2;
            fjaVar.i2 = true;
            fjaVar.g2 = i;
            i2 = i;
        } else {
            riaVar.r0 = -1;
            i = -1;
        }
        int i3 = riaVar.p0;
        int i4 = riaVar.q0;
        if (i3 != i4) {
            riaVar.t0 = 0;
            riaVar.u0 = 0;
            fjaVar.i2 = true;
            int i5 = i3 - i4;
            if (!z) {
                riaVar.u0 = 0 - i5;
                i = riaVar.s0;
            } else {
                riaVar.u0 = i5;
            }
            fjaVar.g2 = i;
            i2 = i;
        } else {
            riaVar.t0 = -1;
        }
        fjaVar.w1.setTopGlowOffset((int) (fjaVar.k2 + i2));
        fjaVar.h1.setTranslationY(fjaVar.k2 + fjaVar.g2);
        fjaVar.H1.setTranslationY(fjaVar.k2 + fjaVar.g2);
        riaVar.invalidate();
    }
}
