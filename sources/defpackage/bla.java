package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class bla extends jb {
    public final cla x;

    public bla(cla claVar, cla claVar2) {
        super(claVar2);
        this.x = claVar;
    }

    @Override
    public final boolean b() {
        qla qlaVar = this.x.g0;
        if (!qlaVar.I && qlaVar.P1) {
            return !qlaVar.j1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        cla claVar = this.x;
        qla qlaVar = claVar.g0;
        int i = qla.P2;
        for (int i2 = 0; i2 < qlaVar.b.getChildCount(); i2++) {
            View childAt = qlaVar.b.getChildAt(i2);
            if (childAt != qlaVar.m1 && childAt != qlaVar.r1 && childAt != qlaVar.J1[1] && childAt != qlaVar.t1 && childAt != qlaVar.i1 && childAt != qlaVar.T1 && childAt != qlaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        rka rkaVar = qlaVar.w1;
        qlaVar.k2 = f;
        int i3 = claVar.b0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = claVar.c0;
            qlaVar.g2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            rkaVar.setTranslationY(f4);
            if (z) {
                qlaVar.x1.setTranslationY(f4);
            } else {
                qlaVar.x1.setTranslationY(f4 + qlaVar.w1.getPaddingTop());
            }
        } else {
            int i5 = claVar.d0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = claVar.e0;
                qlaVar.g2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    rkaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    rkaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        qlaVar.w1.setTopGlowOffset((int) (qlaVar.g2 + qlaVar.k2));
        qlaVar.h1.setTranslationY(qlaVar.g2 + qlaVar.k2);
        qlaVar.H1.setTranslationY(qlaVar.g2 + qlaVar.k2);
        qlaVar.i1.invalidate();
        qlaVar.D0 = qlaVar.k2;
        qlaVar.c.invalidate();
        qlaVar.O0();
        claVar.invalidate();
    }

    @Override
    public final void f() {
        qla qlaVar = this.x.g0;
        vka vkaVar = qlaVar.j1;
        if (vkaVar == null || !vkaVar.o()) {
            Typeface typeface = ul.a;
        }
        qlaVar.i2 = false;
        int i = qlaVar.g2;
        qlaVar.h2 = i;
        qlaVar.w1.setTopGlowOffset(i);
        qlaVar.h1.setTranslationY(qlaVar.g2);
        qlaVar.H1.setTranslationY(qlaVar.g2);
        qlaVar.w1.setTranslationY(0.0f);
        qlaVar.x1.setTranslationY(0.0f);
        qlaVar.O0();
    }

    @Override
    public final void g(boolean z) {
        cla claVar = this.x;
        qla qlaVar = claVar.g0;
        int i = qlaVar.h2;
        int i2 = qlaVar.g2;
        if (i != i2) {
            claVar.b0 = i;
            claVar.c0 = i2;
            qlaVar.i2 = true;
            qlaVar.g2 = i;
            i2 = i;
        } else {
            claVar.b0 = -1;
            i = -1;
        }
        int i3 = claVar.W;
        int i4 = claVar.a0;
        if (i3 != i4) {
            claVar.d0 = 0;
            claVar.e0 = 0;
            qlaVar.i2 = true;
            int i5 = i3 - i4;
            if (!z) {
                claVar.e0 = 0 - i5;
                i = claVar.c0;
            } else {
                claVar.e0 = i5;
            }
            qlaVar.g2 = i;
            i2 = i;
        } else {
            claVar.d0 = -1;
        }
        qlaVar.w1.setTopGlowOffset((int) (qlaVar.k2 + i2));
        qlaVar.h1.setTranslationY(qlaVar.k2 + qlaVar.g2);
        qlaVar.H1.setTranslationY(qlaVar.k2 + qlaVar.g2);
        claVar.invalidate();
    }
}
