package defpackage;

import android.content.Context;
public final class mz3 extends x14 {
    public final pz3 g0;

    public mz3(pz3 pz3Var, Context context, yxb yxbVar) {
        super(context, yxbVar, false, false, false, true, 0, null, cyb.u0(cyb.p6, yxbVar), false);
        this.g0 = pz3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        sz3 sz3Var;
        pz3 pz3Var = this.g0;
        fz3 fz3Var = pz3Var.b;
        oz3 oz3Var = pz3Var.c;
        tz3 tz3Var = pz3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (tz3Var != null && (sz3Var = tz3Var.h) != null) {
            if (sz3Var.getSelectedCategory() != null) {
                int i4 = fz3.r3;
                fz3Var.G1(0, 0);
                tz3Var.h.P1(null);
            }
            tz3Var.h.N1();
            tz3Var.b();
        }
        if (oz3Var != null) {
            oz3Var.D(null);
        }
        while (true) {
            if (i3 < oz3Var.E.size()) {
                i2 = oz3Var.E.keyAt(i3);
                if (oz3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = pz3Var.n;
            if (f >= 0.0f) {
                paddingTop = fz3Var.getPaddingTop();
            } else {
                f = pz3Var.b();
                pz3Var.n = f;
                paddingTop = fz3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - bm.M(102.0f);
            int i5 = fz3.r3;
            fz3Var.G1(i2, M);
        }
        return true;
    }
}
