package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class rk4 implements rg9, sg9 {
    public final cl4 a;

    public rk4(cl4 cl4Var) {
        this.a = cl4Var;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        wk4 wk4Var;
        cl4 cl4Var = this.a;
        if (cl4Var.N.c()) {
            zk4 zk4Var = (zk4) view;
            if (cl4Var.n) {
                if (i != 0) {
                    int M = nm.M(6.0f);
                    RectF rectF = zk4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        cl4Var.N.i(zk4Var.b.a);
                    }
                }
            } else if (i == cl4Var.O && (wk4Var = cl4Var.N) != null) {
                wk4Var.f();
            } else {
                cl4Var.i(zk4Var.b, i);
            }
        }
    }

    @Override
    public final boolean f(int i, View view) {
        cl4 cl4Var = this.a;
        if (cl4Var.N.c() && !cl4Var.n && cl4Var.N.g((zk4) view)) {
            cl4Var.J.j1(true);
            return true;
        }
        return false;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
