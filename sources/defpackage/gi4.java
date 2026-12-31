package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class gi4 implements gb9, hb9 {
    public final qi4 a;

    public gi4(qi4 qi4Var) {
        this.a = qi4Var;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        li4 li4Var;
        qi4 qi4Var = this.a;
        if (qi4Var.N.c()) {
            oi4 oi4Var = (oi4) view;
            if (qi4Var.n) {
                if (i != 0) {
                    int M = pm.M(6.0f);
                    RectF rectF = oi4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        qi4Var.N.G(oi4Var.b.a);
                    }
                }
            } else if (i == qi4Var.O && (li4Var = qi4Var.N) != null) {
                li4Var.f();
            } else {
                qi4Var.i(oi4Var.b, i);
            }
        }
    }

    @Override
    public final boolean f(int i, View view) {
        qi4 qi4Var = this.a;
        if (qi4Var.N.c() && !qi4Var.n && qi4Var.N.k((oi4) view)) {
            qi4Var.J.j1(true);
            return true;
        }
        return false;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
