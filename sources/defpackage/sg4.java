package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class sg4 implements a99, b99 {
    public final ch4 a;

    public sg4(ch4 ch4Var) {
        this.a = ch4Var;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        xg4 xg4Var;
        ch4 ch4Var = this.a;
        if (ch4Var.K.b()) {
            ah4 ah4Var = (ah4) view;
            if (ch4Var.n) {
                if (i != 0) {
                    int M = gl.M(6.0f);
                    RectF rectF = ah4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        ch4Var.K.l(ah4Var.b.a);
                    }
                }
            } else if (i == ch4Var.L && (xg4Var = ch4Var.K) != null) {
                xg4Var.e();
            } else {
                ch4Var.i(ah4Var.b, i);
            }
        }
    }

    @Override
    public final boolean e(int i, View view) {
        ch4 ch4Var = this.a;
        if (ch4Var.K.b() && !ch4Var.n && ch4Var.K.g((ah4) view)) {
            ch4Var.G.h1(true);
            return true;
        }
        return false;
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
