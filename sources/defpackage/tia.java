package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class tia extends gb {
    public final uia x;

    public tia(uia uiaVar, uia uiaVar2) {
        super(uiaVar2);
        this.x = uiaVar;
    }

    @Override
    public final boolean b() {
        ija ijaVar = this.x.w0;
        if (!ijaVar.I && ijaVar.P1) {
            return !ijaVar.j1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        uia uiaVar = this.x;
        ija ijaVar = uiaVar.w0;
        int i = ija.P2;
        for (int i2 = 0; i2 < ijaVar.b.getChildCount(); i2++) {
            View childAt = ijaVar.b.getChildAt(i2);
            if (childAt != ijaVar.m1 && childAt != ijaVar.r1 && childAt != ijaVar.J1[1] && childAt != ijaVar.t1 && childAt != ijaVar.i1 && childAt != ijaVar.T1 && childAt != ijaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        iia iiaVar = ijaVar.w1;
        ijaVar.k2 = f;
        int i3 = uiaVar.r0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = uiaVar.s0;
            ijaVar.g2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            iiaVar.setTranslationY(f4);
            if (z) {
                ijaVar.x1.setTranslationY(f4);
            } else {
                ijaVar.x1.setTranslationY(f4 + ijaVar.w1.getPaddingTop());
            }
        } else {
            int i5 = uiaVar.t0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = uiaVar.u0;
                ijaVar.g2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    iiaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    iiaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        ijaVar.w1.setTopGlowOffset((int) (ijaVar.g2 + ijaVar.k2));
        ijaVar.h1.setTranslationY(ijaVar.g2 + ijaVar.k2);
        ijaVar.H1.setTranslationY(ijaVar.g2 + ijaVar.k2);
        ijaVar.i1.invalidate();
        ijaVar.D0 = ijaVar.k2;
        ijaVar.c.invalidate();
        ijaVar.O0();
        uiaVar.invalidate();
    }

    @Override
    public final void f() {
        ija ijaVar = this.x.w0;
        nia niaVar = ijaVar.j1;
        if (niaVar == null || !niaVar.o()) {
            Typeface typeface = gl.a;
        }
        ijaVar.i2 = false;
        int i = ijaVar.g2;
        ijaVar.h2 = i;
        ijaVar.w1.setTopGlowOffset(i);
        ijaVar.h1.setTranslationY(ijaVar.g2);
        ijaVar.H1.setTranslationY(ijaVar.g2);
        ijaVar.w1.setTranslationY(0.0f);
        ijaVar.x1.setTranslationY(0.0f);
        ijaVar.O0();
    }

    @Override
    public final void g(boolean z) {
        uia uiaVar = this.x;
        ija ijaVar = uiaVar.w0;
        int i = ijaVar.h2;
        int i2 = ijaVar.g2;
        if (i != i2) {
            uiaVar.r0 = i;
            uiaVar.s0 = i2;
            ijaVar.i2 = true;
            ijaVar.g2 = i;
            i2 = i;
        } else {
            uiaVar.r0 = -1;
            i = -1;
        }
        int i3 = uiaVar.p0;
        int i4 = uiaVar.q0;
        if (i3 != i4) {
            uiaVar.t0 = 0;
            uiaVar.u0 = 0;
            ijaVar.i2 = true;
            int i5 = i3 - i4;
            if (!z) {
                uiaVar.u0 = 0 - i5;
                i = uiaVar.s0;
            } else {
                uiaVar.u0 = i5;
            }
            ijaVar.g2 = i;
            i2 = i;
        } else {
            uiaVar.t0 = -1;
        }
        ijaVar.w1.setTopGlowOffset((int) (ijaVar.k2 + i2));
        ijaVar.h1.setTranslationY(ijaVar.k2 + ijaVar.g2);
        ijaVar.H1.setTranslationY(ijaVar.k2 + ijaVar.g2);
        uiaVar.invalidate();
    }
}
