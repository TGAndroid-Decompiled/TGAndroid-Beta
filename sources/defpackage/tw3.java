package defpackage;

import android.content.Context;
public final class tw3 extends gz3 {
    public final xw3 g0;

    public tw3(xw3 xw3Var, Context context, kqb kqbVar) {
        super(context, kqbVar, false, false, false, true, 0, null, pqb.v0(pqb.v6, kqbVar), false);
        this.g0 = xw3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        ax3 ax3Var;
        xw3 xw3Var = this.g0;
        mw3 mw3Var = xw3Var.b;
        ww3 ww3Var = xw3Var.c;
        bx3 bx3Var = xw3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (bx3Var != null && (ax3Var = bx3Var.h) != null) {
            if (ax3Var.getSelectedCategory() != null) {
                int i4 = mw3.q3;
                mw3Var.C1(0, 0);
                bx3Var.h.L1(null);
            }
            bx3Var.h.J1();
            bx3Var.b();
        }
        if (ww3Var != null) {
            ww3Var.D(null);
        }
        while (true) {
            if (i3 < ww3Var.E.size()) {
                i2 = ww3Var.E.keyAt(i3);
                if (ww3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = xw3Var.n;
            if (f >= 0.0f) {
                paddingTop = mw3Var.getPaddingTop();
            } else {
                f = xw3Var.b();
                xw3Var.n = f;
                paddingTop = mw3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - gl.M(102.0f);
            int i5 = mw3.q3;
            mw3Var.C1(i2, M);
        }
        return true;
    }
}
