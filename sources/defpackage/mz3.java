package defpackage;

import android.content.Context;
public final class mz3 extends x14 {
    public final qz3 g0;

    public mz3(qz3 qz3Var, Context context, k0c k0cVar) {
        super(context, k0cVar, false, false, false, true, 0, null, p0c.u0(p0c.p6, k0cVar), false);
        this.g0 = qz3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        tz3 tz3Var;
        qz3 qz3Var = this.g0;
        fz3 fz3Var = qz3Var.b;
        pz3 pz3Var = qz3Var.c;
        uz3 uz3Var = qz3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (uz3Var != null && (tz3Var = uz3Var.h) != null) {
            if (tz3Var.getSelectedCategory() != null) {
                int i4 = fz3.o3;
                fz3Var.H1(0, 0);
                uz3Var.h.Q1(null);
            }
            uz3Var.h.O1();
            uz3Var.b();
        }
        if (pz3Var != null) {
            pz3Var.D(null);
        }
        while (true) {
            if (i3 < pz3Var.E.size()) {
                i2 = pz3Var.E.keyAt(i3);
                if (pz3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = qz3Var.n;
            if (f >= 0.0f) {
                paddingTop = fz3Var.getPaddingTop();
            } else {
                f = qz3Var.b();
                qz3Var.n = f;
                paddingTop = fz3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - bm.M(102.0f);
            int i5 = fz3.o3;
            fz3Var.H1(i2, M);
        }
        return true;
    }
}
