package defpackage;

import android.content.Context;
public final class py3 extends b14 {
    public final sy3 g0;

    public py3(sy3 sy3Var, Context context, stb stbVar) {
        super(context, stbVar, false, false, false, true, 0, null, wtb.v0(wtb.v6, stbVar), false);
        this.g0 = sy3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        vy3 vy3Var;
        sy3 sy3Var = this.g0;
        iy3 iy3Var = sy3Var.b;
        ry3 ry3Var = sy3Var.c;
        wy3 wy3Var = sy3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (wy3Var != null && (vy3Var = wy3Var.h) != null) {
            if (vy3Var.getSelectedCategory() != null) {
                int i4 = iy3.q3;
                iy3Var.G1(0, 0);
                wy3Var.h.P1(null);
            }
            wy3Var.h.N1();
            wy3Var.b();
        }
        if (ry3Var != null) {
            ry3Var.D(null);
        }
        while (true) {
            if (i3 < ry3Var.E.size()) {
                i2 = ry3Var.E.keyAt(i3);
                if (ry3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = sy3Var.n;
            if (f >= 0.0f) {
                paddingTop = iy3Var.getPaddingTop();
            } else {
                f = sy3Var.b();
                sy3Var.n = f;
                paddingTop = iy3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - pl.M(102.0f);
            int i5 = iy3.q3;
            iy3Var.G1(i2, M);
        }
        return true;
    }
}
