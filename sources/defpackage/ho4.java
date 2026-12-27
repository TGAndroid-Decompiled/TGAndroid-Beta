package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class ho4 implements do9, eo9 {
    public final so4 a;

    public ho4(so4 so4Var) {
        this.a = so4Var;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        no4 no4Var;
        so4 so4Var = this.a;
        if (so4Var.N.b()) {
            qo4 qo4Var = (qo4) view;
            if (so4Var.n) {
                if (i != 0) {
                    int M = an.M(6.0f);
                    RectF rectF = qo4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        so4Var.N.n(qo4Var.b.a);
                    }
                }
            } else if (i == so4Var.O && (no4Var = so4Var.N) != null) {
                no4Var.f();
            } else {
                so4Var.i(qo4Var.b, i);
            }
        }
    }

    @Override
    public final boolean e(int i, View view) {
        so4 so4Var = this.a;
        if (so4Var.N.b() && !so4Var.n && so4Var.N.i((qo4) view)) {
            so4Var.J.j1(true);
            return true;
        }
        return false;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
