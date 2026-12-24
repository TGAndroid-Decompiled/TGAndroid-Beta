package defpackage;

import android.content.Context;
public final class p34 extends a64 {
    public final s34 j0;

    public p34(s34 s34Var, Context context, h8c h8cVar) {
        super(context, h8cVar, false, false, false, true, 0, null, l8c.u0(l8c.p6, h8cVar), false);
        this.j0 = s34Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        v34 v34Var;
        s34 s34Var = this.j0;
        h34 h34Var = s34Var.b;
        r34 r34Var = s34Var.c;
        w34 w34Var = s34Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (w34Var != null && (v34Var = w34Var.h) != null) {
            if (v34Var.getSelectedCategory() != null) {
                int i4 = h34.r3;
                h34Var.H1(0, 0);
                w34Var.h.Q1(null);
            }
            w34Var.h.O1();
            w34Var.b();
        }
        if (r34Var != null) {
            r34Var.D(null);
        }
        while (true) {
            if (i3 < r34Var.H.size()) {
                i2 = r34Var.H.keyAt(i3);
                if (r34Var.H.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = s34Var.n;
            if (f >= 0.0f) {
                paddingTop = h34Var.getPaddingTop();
            } else {
                f = s34Var.b();
                s34Var.n = f;
                paddingTop = h34Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - cn.M(102.0f);
            int i5 = h34.r3;
            h34Var.H1(i2, M);
        }
        return true;
    }
}
