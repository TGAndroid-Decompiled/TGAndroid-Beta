package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class nha extends kb {
    public final oha x;

    public nha(oha ohaVar, oha ohaVar2) {
        super(ohaVar2);
        this.x = ohaVar;
    }

    @Override
    public final boolean b() {
        bia biaVar = this.x.k0;
        if (!biaVar.L && biaVar.S1) {
            return !biaVar.m1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        oha ohaVar = this.x;
        bia biaVar = ohaVar.k0;
        int i = bia.S2;
        for (int i2 = 0; i2 < biaVar.b.getChildCount(); i2++) {
            View childAt = biaVar.b.getChildAt(i2);
            if (childAt != biaVar.p1 && childAt != biaVar.u1 && childAt != biaVar.M1[1] && childAt != biaVar.w1 && childAt != biaVar.l1 && childAt != biaVar.W1 && childAt != biaVar.o1) {
                childAt.setTranslationY(f);
            }
        }
        dha dhaVar = biaVar.z1;
        biaVar.n2 = f;
        int i3 = ohaVar.f0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = ohaVar.g0;
            biaVar.j2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            dhaVar.setTranslationY(f4);
            if (z) {
                biaVar.A1.setTranslationY(f4);
            } else {
                biaVar.A1.setTranslationY(f4 + biaVar.z1.getPaddingTop());
            }
        } else {
            int i5 = ohaVar.h0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = ohaVar.i0;
                biaVar.j2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    dhaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    dhaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        biaVar.z1.setTopGlowOffset((int) (biaVar.j2 + biaVar.n2));
        biaVar.k1.setTranslationY(biaVar.j2 + biaVar.n2);
        biaVar.K1.setTranslationY(biaVar.j2 + biaVar.n2);
        biaVar.l1.invalidate();
        biaVar.G0 = biaVar.n2;
        biaVar.c.invalidate();
        biaVar.P0();
        ohaVar.invalidate();
    }

    @Override
    public final void f() {
        bia biaVar = this.x.k0;
        hha hhaVar = biaVar.m1;
        if (hhaVar == null || !hhaVar.o()) {
            Typeface typeface = pm.a;
        }
        biaVar.l2 = false;
        int i = biaVar.j2;
        biaVar.k2 = i;
        biaVar.z1.setTopGlowOffset(i);
        biaVar.k1.setTranslationY(biaVar.j2);
        biaVar.K1.setTranslationY(biaVar.j2);
        biaVar.z1.setTranslationY(0.0f);
        biaVar.A1.setTranslationY(0.0f);
        biaVar.P0();
    }

    @Override
    public final void g(boolean z) {
        oha ohaVar = this.x;
        bia biaVar = ohaVar.k0;
        int i = biaVar.k2;
        int i2 = biaVar.j2;
        if (i != i2) {
            ohaVar.f0 = i;
            ohaVar.g0 = i2;
            biaVar.l2 = true;
            biaVar.j2 = i;
            i2 = i;
        } else {
            ohaVar.f0 = -1;
            i = -1;
        }
        int i3 = ohaVar.d0;
        int i4 = ohaVar.e0;
        if (i3 != i4) {
            ohaVar.h0 = 0;
            ohaVar.i0 = 0;
            biaVar.l2 = true;
            int i5 = i3 - i4;
            if (!z) {
                ohaVar.i0 = 0 - i5;
                i = ohaVar.g0;
            } else {
                ohaVar.i0 = i5;
            }
            biaVar.j2 = i;
            i2 = i;
        } else {
            ohaVar.h0 = -1;
        }
        biaVar.z1.setTopGlowOffset((int) (biaVar.n2 + i2));
        biaVar.k1.setTranslationY(biaVar.n2 + biaVar.j2);
        biaVar.K1.setTranslationY(biaVar.n2 + biaVar.j2);
        ohaVar.invalidate();
    }
}
