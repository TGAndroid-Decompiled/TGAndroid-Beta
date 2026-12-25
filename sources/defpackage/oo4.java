package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class oo4 implements jn9, kn9 {
    public final ap4 a;

    public oo4(ap4 ap4Var) {
        this.a = ap4Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final boolean d(int i, View view) {
        ap4 ap4Var = this.a;
        if (ap4Var.N.b() && !ap4Var.n && ap4Var.N.f((xo4) view)) {
            ap4Var.J.j1(true);
            return true;
        }
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        uo4 uo4Var;
        ap4 ap4Var = this.a;
        if (ap4Var.N.b()) {
            xo4 xo4Var = (xo4) view;
            if (ap4Var.n) {
                if (i != 0) {
                    int M = cn.M(6.0f);
                    RectF rectF = xo4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        ap4Var.N.i(xo4Var.b.a);
                    }
                }
            } else if (i == ap4Var.O && (uo4Var = ap4Var.N) != null) {
                uo4Var.e();
            } else {
                ap4Var.i(xo4Var.b, i);
            }
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
