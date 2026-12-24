package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class sj4 implements qh9, rh9 {
    public final ck4 a;

    public sj4(ck4 ck4Var) {
        this.a = ck4Var;
    }

    @Override
    public final boolean e(int i, View view) {
        ck4 ck4Var = this.a;
        if (ck4Var.K.b() && !ck4Var.n && ck4Var.K.h((ak4) view)) {
            ck4Var.G.j1(true);
            return true;
        }
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        xj4 xj4Var;
        ck4 ck4Var = this.a;
        if (ck4Var.K.b()) {
            ak4 ak4Var = (ak4) view;
            if (ck4Var.n) {
                if (i != 0) {
                    int M = bm.M(6.0f);
                    RectF rectF = ak4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        ck4Var.K.A(ak4Var.b.a);
                    }
                }
            } else if (i == ck4Var.L && (xj4Var = ck4Var.K) != null) {
                xj4Var.e();
            } else {
                ck4Var.i(ak4Var.b, i);
            }
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
