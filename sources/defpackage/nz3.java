package defpackage;

import android.content.Context;
public final class nz3 extends y14 {
    public final qz3 g0;

    public nz3(qz3 qz3Var, Context context, cyb cybVar) {
        super(context, cybVar, false, false, false, true, 0, null, gyb.u0(gyb.p6, cybVar), false);
        this.g0 = qz3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        tz3 tz3Var;
        qz3 qz3Var = this.g0;
        gz3 gz3Var = qz3Var.b;
        pz3 pz3Var = qz3Var.c;
        uz3 uz3Var = qz3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (uz3Var != null && (tz3Var = uz3Var.h) != null) {
            if (tz3Var.getSelectedCategory() != null) {
                int i4 = gz3.r3;
                gz3Var.G1(0, 0);
                uz3Var.h.P1(null);
            }
            uz3Var.h.N1();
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
                paddingTop = gz3Var.getPaddingTop();
            } else {
                f = qz3Var.b();
                qz3Var.n = f;
                paddingTop = gz3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - bm.M(102.0f);
            int i5 = gz3.r3;
            gz3Var.G1(i2, M);
        }
        return true;
    }
}
