package defpackage;

import android.content.Context;
public final class uy3 extends f14 {
    public final xy3 g0;

    public uy3(xy3 xy3Var, Context context, nvb nvbVar) {
        super(context, nvbVar, false, false, false, true, 0, null, svb.w0(svb.v6, nvbVar), false);
        this.g0 = xy3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        az3 az3Var;
        xy3 xy3Var = this.g0;
        ny3 ny3Var = xy3Var.b;
        wy3 wy3Var = xy3Var.c;
        bz3 bz3Var = xy3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (bz3Var != null && (az3Var = bz3Var.h) != null) {
            if (az3Var.getSelectedCategory() != null) {
                int i4 = ny3.r3;
                ny3Var.G1(0, 0);
                bz3Var.h.P1(null);
            }
            bz3Var.h.N1();
            bz3Var.b();
        }
        if (wy3Var != null) {
            wy3Var.D(null);
        }
        while (true) {
            if (i3 < wy3Var.E.size()) {
                i2 = wy3Var.E.keyAt(i3);
                if (wy3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = xy3Var.n;
            if (f >= 0.0f) {
                paddingTop = ny3Var.getPaddingTop();
            } else {
                f = xy3Var.b();
                xy3Var.n = f;
                paddingTop = ny3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - ul.M(102.0f);
            int i5 = ny3.r3;
            ny3Var.G1(i2, M);
        }
        return true;
    }
}
