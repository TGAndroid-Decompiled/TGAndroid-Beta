package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class mwa extends kb {
    public final nwa x;

    public mwa(nwa nwaVar, nwa nwaVar2) {
        super(nwaVar2);
        this.x = nwaVar;
    }

    @Override
    public final boolean b() {
        bxa bxaVar = this.x.k0;
        if (!bxaVar.L && bxaVar.S1) {
            return !bxaVar.m1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        nwa nwaVar = this.x;
        bxa bxaVar = nwaVar.k0;
        int i = bxa.S2;
        for (int i2 = 0; i2 < bxaVar.b.getChildCount(); i2++) {
            View childAt = bxaVar.b.getChildAt(i2);
            if (childAt != bxaVar.p1 && childAt != bxaVar.u1 && childAt != bxaVar.M1[1] && childAt != bxaVar.w1 && childAt != bxaVar.l1 && childAt != bxaVar.W1 && childAt != bxaVar.o1) {
                childAt.setTranslationY(f);
            }
        }
        cwa cwaVar = bxaVar.z1;
        bxaVar.n2 = f;
        int i3 = nwaVar.f0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = nwaVar.g0;
            bxaVar.j2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            cwaVar.setTranslationY(f4);
            if (z) {
                bxaVar.A1.setTranslationY(f4);
            } else {
                bxaVar.A1.setTranslationY(f4 + bxaVar.z1.getPaddingTop());
            }
        } else {
            int i5 = nwaVar.h0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = nwaVar.i0;
                bxaVar.j2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    cwaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    cwaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        bxaVar.z1.setTopGlowOffset((int) (bxaVar.j2 + bxaVar.n2));
        bxaVar.k1.setTranslationY(bxaVar.j2 + bxaVar.n2);
        bxaVar.K1.setTranslationY(bxaVar.j2 + bxaVar.n2);
        bxaVar.l1.invalidate();
        bxaVar.G0 = bxaVar.n2;
        bxaVar.c.invalidate();
        bxaVar.P0();
        nwaVar.invalidate();
    }

    @Override
    public final void f() {
        bxa bxaVar = this.x.k0;
        gwa gwaVar = bxaVar.m1;
        if (gwaVar == null || !gwaVar.o()) {
            Typeface typeface = an.a;
        }
        bxaVar.l2 = false;
        int i = bxaVar.j2;
        bxaVar.k2 = i;
        bxaVar.z1.setTopGlowOffset(i);
        bxaVar.k1.setTranslationY(bxaVar.j2);
        bxaVar.K1.setTranslationY(bxaVar.j2);
        bxaVar.z1.setTranslationY(0.0f);
        bxaVar.A1.setTranslationY(0.0f);
        bxaVar.P0();
    }

    @Override
    public final void g(boolean z) {
        nwa nwaVar = this.x;
        bxa bxaVar = nwaVar.k0;
        int i = bxaVar.k2;
        int i2 = bxaVar.j2;
        if (i != i2) {
            nwaVar.f0 = i;
            nwaVar.g0 = i2;
            bxaVar.l2 = true;
            bxaVar.j2 = i;
            i2 = i;
        } else {
            nwaVar.f0 = -1;
            i = -1;
        }
        int i3 = nwaVar.d0;
        int i4 = nwaVar.e0;
        if (i3 != i4) {
            nwaVar.h0 = 0;
            nwaVar.i0 = 0;
            bxaVar.l2 = true;
            int i5 = i3 - i4;
            if (!z) {
                nwaVar.i0 = 0 - i5;
                i = nwaVar.g0;
            } else {
                nwaVar.i0 = i5;
            }
            bxaVar.j2 = i;
            i2 = i;
        } else {
            nwaVar.h0 = -1;
        }
        bxaVar.z1.setTopGlowOffset((int) (bxaVar.n2 + i2));
        bxaVar.k1.setTranslationY(bxaVar.n2 + bxaVar.j2);
        bxaVar.K1.setTranslationY(bxaVar.n2 + bxaVar.j2);
        nwaVar.invalidate();
    }
}
