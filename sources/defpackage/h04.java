package defpackage;

import android.content.Context;
public final class h04 extends q24 {
    public final k04 j0;

    public h04(k04 k04Var, Context context, wie wieVar) {
        super(context, wieVar, false, false, false, true, 0, null, aje.u0(aje.p6, wieVar), false);
        this.j0 = k04Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        n04 n04Var;
        k04 k04Var = this.j0;
        a04 a04Var = k04Var.b;
        j04 j04Var = k04Var.c;
        o04 o04Var = k04Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (o04Var != null && (n04Var = o04Var.h) != null) {
            if (n04Var.getSelectedCategory() != null) {
                int i4 = a04.r3;
                a04Var.I1(0, 0);
                o04Var.h.R1(null);
            }
            o04Var.h.P1();
            o04Var.b();
        }
        if (j04Var != null) {
            j04Var.D(null);
        }
        while (true) {
            if (i3 < j04Var.H.size()) {
                i2 = j04Var.H.keyAt(i3);
                if (j04Var.H.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = k04Var.n;
            if (f >= 0.0f) {
                paddingTop = a04Var.getPaddingTop();
            } else {
                f = k04Var.b();
                k04Var.n = f;
                paddingTop = a04Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - nm.M(102.0f);
            int i5 = a04.r3;
            a04Var.I1(i2, M);
        }
        return true;
    }
}
