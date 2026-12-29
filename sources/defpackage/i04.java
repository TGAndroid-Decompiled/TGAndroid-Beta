package defpackage;

import android.content.Context;
public final class i04 extends r24 {
    public final l04 j0;

    public i04(l04 l04Var, Context context, ule uleVar) {
        super(context, uleVar, false, false, false, true, 0, null, yle.u0(yle.p6, uleVar), false);
        this.j0 = l04Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        o04 o04Var;
        l04 l04Var = this.j0;
        b04 b04Var = l04Var.b;
        k04 k04Var = l04Var.c;
        p04 p04Var = l04Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (p04Var != null && (o04Var = p04Var.h) != null) {
            if (o04Var.getSelectedCategory() != null) {
                int i4 = b04.r3;
                b04Var.I1(0, 0);
                p04Var.h.R1(null);
            }
            p04Var.h.P1();
            p04Var.b();
        }
        if (k04Var != null) {
            k04Var.D(null);
        }
        while (true) {
            if (i3 < k04Var.H.size()) {
                i2 = k04Var.H.keyAt(i3);
                if (k04Var.H.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = l04Var.n;
            if (f >= 0.0f) {
                paddingTop = b04Var.getPaddingTop();
            } else {
                f = l04Var.b();
                l04Var.n = f;
                paddingTop = b04Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - nm.M(102.0f);
            int i5 = b04.r3;
            b04Var.I1(i2, M);
        }
        return true;
    }
}
