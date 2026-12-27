package defpackage;

import android.content.Context;
public final class k34 extends u54 {
    public final n34 j0;

    public k34(n34 n34Var, Context context, krd krdVar) {
        super(context, krdVar, false, false, false, true, 0, null, ord.u0(ord.p6, krdVar), false);
        this.j0 = n34Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        q34 q34Var;
        n34 n34Var = this.j0;
        c34 c34Var = n34Var.b;
        m34 m34Var = n34Var.c;
        r34 r34Var = n34Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (r34Var != null && (q34Var = r34Var.h) != null) {
            if (q34Var.getSelectedCategory() != null) {
                int i4 = c34.r3;
                c34Var.I1(0, 0);
                r34Var.h.R1(null);
            }
            r34Var.h.P1();
            r34Var.b();
        }
        if (m34Var != null) {
            m34Var.D(null);
        }
        while (true) {
            if (i3 < m34Var.H.size()) {
                i2 = m34Var.H.keyAt(i3);
                if (m34Var.H.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = n34Var.n;
            if (f >= 0.0f) {
                paddingTop = c34Var.getPaddingTop();
            } else {
                f = n34Var.b();
                n34Var.n = f;
                paddingTop = c34Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - an.M(102.0f);
            int i5 = c34.r3;
            c34Var.I1(i2, M);
        }
        return true;
    }
}
