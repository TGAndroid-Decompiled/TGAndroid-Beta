package defpackage;

import android.content.Context;
public final class qy3 extends b14 {
    public final ty3 g0;

    public qy3(ty3 ty3Var, Context context, hvb hvbVar) {
        super(context, hvbVar, false, false, false, true, 0, null, lvb.v0(lvb.v6, hvbVar), false);
        this.g0 = ty3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        wy3 wy3Var;
        ty3 ty3Var = this.g0;
        jy3 jy3Var = ty3Var.b;
        sy3 sy3Var = ty3Var.c;
        xy3 xy3Var = ty3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (xy3Var != null && (wy3Var = xy3Var.h) != null) {
            if (wy3Var.getSelectedCategory() != null) {
                int i4 = jy3.q3;
                jy3Var.F1(0, 0);
                xy3Var.h.O1(null);
            }
            xy3Var.h.M1();
            xy3Var.b();
        }
        if (sy3Var != null) {
            sy3Var.D(null);
        }
        while (true) {
            if (i3 < sy3Var.E.size()) {
                i2 = sy3Var.E.keyAt(i3);
                if (sy3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = ty3Var.n;
            if (f >= 0.0f) {
                paddingTop = jy3Var.getPaddingTop();
            } else {
                f = ty3Var.b();
                ty3Var.n = f;
                paddingTop = jy3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - pl.M(102.0f);
            int i5 = jy3.q3;
            jy3Var.F1(i2, M);
        }
        return true;
    }
}
