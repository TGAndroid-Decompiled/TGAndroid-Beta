package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class iga extends gb {
    public final jga x;

    public iga(jga jgaVar, jga jgaVar2) {
        super(jgaVar2);
        this.x = jgaVar;
    }

    @Override
    public final boolean b() {
        xga xgaVar = this.x.q0;
        if (!xgaVar.J && xgaVar.T1) {
            return !xgaVar.n1.m();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        jga jgaVar = this.x;
        xga xgaVar = jgaVar.q0;
        int i = xga.T2;
        for (int i2 = 0; i2 < xgaVar.b.getChildCount(); i2++) {
            View childAt = xgaVar.b.getChildAt(i2);
            if (childAt != xgaVar.q1 && childAt != xgaVar.v1 && childAt != xgaVar.N1[1] && childAt != xgaVar.x1 && childAt != xgaVar.m1 && childAt != xgaVar.X1 && childAt != xgaVar.p1) {
                childAt.setTranslationY(f);
            }
        }
        yfa yfaVar = xgaVar.A1;
        xgaVar.o2 = f;
        int i3 = jgaVar.l0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = jgaVar.m0;
            xgaVar.k2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            yfaVar.setTranslationY(f4);
            if (z) {
                xgaVar.B1.setTranslationY(f4);
            } else {
                xgaVar.B1.setTranslationY(f4 + xgaVar.A1.getPaddingTop());
            }
        } else {
            int i5 = jgaVar.n0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = jgaVar.o0;
                xgaVar.k2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    yfaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    yfaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        xgaVar.A1.setTopGlowOffset((int) (xgaVar.k2 + xgaVar.o2));
        xgaVar.l1.setTranslationY(xgaVar.k2 + xgaVar.o2);
        xgaVar.L1.setTranslationY(xgaVar.k2 + xgaVar.o2);
        xgaVar.m1.invalidate();
        xgaVar.F0 = xgaVar.o2;
        xgaVar.c.invalidate();
        xgaVar.U0();
        jgaVar.invalidate();
    }

    @Override
    public final void f() {
        xga xgaVar = this.x.q0;
        cga cgaVar = xgaVar.n1;
        if (cgaVar == null || !cgaVar.m()) {
            Typeface typeface = gl.a;
        }
        xgaVar.m2 = false;
        int i = xgaVar.k2;
        xgaVar.l2 = i;
        xgaVar.A1.setTopGlowOffset(i);
        xgaVar.l1.setTranslationY(xgaVar.k2);
        xgaVar.L1.setTranslationY(xgaVar.k2);
        xgaVar.A1.setTranslationY(0.0f);
        xgaVar.B1.setTranslationY(0.0f);
        xgaVar.U0();
    }

    @Override
    public final void g(int i, boolean z) {
        jga jgaVar = this.x;
        xga xgaVar = jgaVar.q0;
        int i2 = xgaVar.l2;
        int i3 = xgaVar.k2;
        if (i2 != i3) {
            jgaVar.l0 = i2;
            jgaVar.m0 = i3;
            xgaVar.m2 = true;
            xgaVar.k2 = i2;
            i3 = i2;
        } else {
            jgaVar.l0 = -1;
            i2 = -1;
        }
        int i4 = jgaVar.j0;
        int i5 = jgaVar.k0;
        if (i4 != i5) {
            jgaVar.n0 = 0;
            jgaVar.o0 = 0;
            xgaVar.m2 = true;
            int i6 = i4 - i5;
            if (!z) {
                jgaVar.o0 = 0 - i6;
                i2 = jgaVar.m0;
            } else {
                jgaVar.o0 = i6;
            }
            xgaVar.k2 = i2;
            i3 = i2;
        } else {
            jgaVar.n0 = -1;
        }
        xgaVar.A1.setTopGlowOffset((int) (xgaVar.o2 + i3));
        xgaVar.l1.setTranslationY(xgaVar.o2 + xgaVar.k2);
        xgaVar.L1.setTranslationY(xgaVar.o2 + xgaVar.k2);
        jgaVar.invalidate();
    }
}
