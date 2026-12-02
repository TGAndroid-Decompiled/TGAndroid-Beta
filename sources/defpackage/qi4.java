package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class qi4 implements bc9, cc9 {
    public final aj4 a;

    public qi4(aj4 aj4Var) {
        this.a = aj4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        aj4 aj4Var = this.a;
        if (aj4Var.K.b() && !aj4Var.n && aj4Var.K.k((yi4) view)) {
            aj4Var.G.i1(true);
            return true;
        }
        return false;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        vi4 vi4Var;
        aj4 aj4Var = this.a;
        if (aj4Var.K.b()) {
            yi4 yi4Var = (yi4) view;
            if (aj4Var.n) {
                if (i != 0) {
                    int M = ol.M(6.0f);
                    RectF rectF = yi4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        aj4Var.K.p(yi4Var.b.a);
                    }
                }
            } else if (i == aj4Var.L && (vi4Var = aj4Var.K) != null) {
                vi4Var.e();
            } else {
                aj4Var.i(yi4Var.b, i);
            }
        }
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
