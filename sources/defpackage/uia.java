package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class uia extends gb {
    public final via x;

    public uia(via viaVar, via viaVar2) {
        super(viaVar2);
        this.x = viaVar;
    }

    @Override
    public final boolean b() {
        jja jjaVar = this.x.w0;
        if (!jjaVar.I && jjaVar.P1) {
            return !jjaVar.j1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        via viaVar = this.x;
        jja jjaVar = viaVar.w0;
        int i = jja.P2;
        for (int i2 = 0; i2 < jjaVar.b.getChildCount(); i2++) {
            View childAt = jjaVar.b.getChildAt(i2);
            if (childAt != jjaVar.m1 && childAt != jjaVar.r1 && childAt != jjaVar.J1[1] && childAt != jjaVar.t1 && childAt != jjaVar.i1 && childAt != jjaVar.T1 && childAt != jjaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        jia jiaVar = jjaVar.w1;
        jjaVar.k2 = f;
        int i3 = viaVar.r0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = viaVar.s0;
            jjaVar.g2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            jiaVar.setTranslationY(f4);
            if (z) {
                jjaVar.x1.setTranslationY(f4);
            } else {
                jjaVar.x1.setTranslationY(f4 + jjaVar.w1.getPaddingTop());
            }
        } else {
            int i5 = viaVar.t0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = viaVar.u0;
                jjaVar.g2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    jiaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    jiaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        jjaVar.w1.setTopGlowOffset((int) (jjaVar.g2 + jjaVar.k2));
        jjaVar.h1.setTranslationY(jjaVar.g2 + jjaVar.k2);
        jjaVar.H1.setTranslationY(jjaVar.g2 + jjaVar.k2);
        jjaVar.i1.invalidate();
        jjaVar.D0 = jjaVar.k2;
        jjaVar.c.invalidate();
        jjaVar.O0();
        viaVar.invalidate();
    }

    @Override
    public final void f() {
        jja jjaVar = this.x.w0;
        oia oiaVar = jjaVar.j1;
        if (oiaVar == null || !oiaVar.o()) {
            Typeface typeface = gl.a;
        }
        jjaVar.i2 = false;
        int i = jjaVar.g2;
        jjaVar.h2 = i;
        jjaVar.w1.setTopGlowOffset(i);
        jjaVar.h1.setTranslationY(jjaVar.g2);
        jjaVar.H1.setTranslationY(jjaVar.g2);
        jjaVar.w1.setTranslationY(0.0f);
        jjaVar.x1.setTranslationY(0.0f);
        jjaVar.O0();
    }

    @Override
    public final void g(boolean z) {
        via viaVar = this.x;
        jja jjaVar = viaVar.w0;
        int i = jjaVar.h2;
        int i2 = jjaVar.g2;
        if (i != i2) {
            viaVar.r0 = i;
            viaVar.s0 = i2;
            jjaVar.i2 = true;
            jjaVar.g2 = i;
            i2 = i;
        } else {
            viaVar.r0 = -1;
            i = -1;
        }
        int i3 = viaVar.p0;
        int i4 = viaVar.q0;
        if (i3 != i4) {
            viaVar.t0 = 0;
            viaVar.u0 = 0;
            jjaVar.i2 = true;
            int i5 = i3 - i4;
            if (!z) {
                viaVar.u0 = 0 - i5;
                i = viaVar.s0;
            } else {
                viaVar.u0 = i5;
            }
            jjaVar.g2 = i;
            i2 = i;
        } else {
            viaVar.t0 = -1;
        }
        jjaVar.w1.setTopGlowOffset((int) (jjaVar.k2 + i2));
        jjaVar.h1.setTranslationY(jjaVar.k2 + jjaVar.g2);
        jjaVar.H1.setTranslationY(jjaVar.k2 + jjaVar.g2);
        viaVar.invalidate();
    }
}
