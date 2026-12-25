package defpackage;

import android.content.Context;
public final class n34 extends y54 {
    public final q34 j0;

    public n34(q34 q34Var, Context context, z6c z6cVar) {
        super(context, z6cVar, false, false, false, true, 0, null, d7c.u0(d7c.p6, z6cVar), false);
        this.j0 = q34Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        t34 t34Var;
        q34 q34Var = this.j0;
        f34 f34Var = q34Var.b;
        p34 p34Var = q34Var.c;
        u34 u34Var = q34Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (u34Var != null && (t34Var = u34Var.h) != null) {
            if (t34Var.getSelectedCategory() != null) {
                int i4 = f34.r3;
                f34Var.I1(0, 0);
                u34Var.h.R1(null);
            }
            u34Var.h.P1();
            u34Var.b();
        }
        if (p34Var != null) {
            p34Var.D(null);
        }
        while (true) {
            if (i3 < p34Var.H.size()) {
                i2 = p34Var.H.keyAt(i3);
                if (p34Var.H.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = q34Var.n;
            if (f >= 0.0f) {
                paddingTop = f34Var.getPaddingTop();
            } else {
                f = q34Var.b();
                q34Var.n = f;
                paddingTop = f34Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - cn.M(102.0f);
            int i5 = f34.r3;
            f34Var.I1(i2, M);
        }
        return true;
    }
}
