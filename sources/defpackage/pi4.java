package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class pi4 implements ac9, bc9 {
    public final zi4 a;

    public pi4(zi4 zi4Var) {
        this.a = zi4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        zi4 zi4Var = this.a;
        if (zi4Var.K.b() && !zi4Var.n && zi4Var.K.k((xi4) view)) {
            zi4Var.G.i1(true);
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
        ui4 ui4Var;
        zi4 zi4Var = this.a;
        if (zi4Var.K.b()) {
            xi4 xi4Var = (xi4) view;
            if (zi4Var.n) {
                if (i != 0) {
                    int M = ol.M(6.0f);
                    RectF rectF = xi4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        zi4Var.K.p(xi4Var.b.a);
                    }
                }
            } else if (i == zi4Var.L && (ui4Var = zi4Var.K) != null) {
                ui4Var.e();
            } else {
                zi4Var.i(xi4Var.b, i);
            }
        }
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
