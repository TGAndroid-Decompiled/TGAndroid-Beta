package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class dj4 implements rd9, sd9 {
    public final nj4 a;

    public dj4(nj4 nj4Var) {
        this.a = nj4Var;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        ij4 ij4Var;
        nj4 nj4Var = this.a;
        if (nj4Var.K.b()) {
            lj4 lj4Var = (lj4) view;
            if (nj4Var.n) {
                if (i != 0) {
                    int M = ul.M(6.0f);
                    RectF rectF = lj4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        nj4Var.K.q(lj4Var.b.a);
                    }
                }
            } else if (i == nj4Var.L && (ij4Var = nj4Var.K) != null) {
                ij4Var.d();
            } else {
                nj4Var.i(lj4Var.b, i);
            }
        }
    }

    @Override
    public final boolean d(int i, View view) {
        nj4 nj4Var = this.a;
        if (nj4Var.K.b() && !nj4Var.n && nj4Var.K.f((lj4) view)) {
            nj4Var.G.i1(true);
            return true;
        }
        return false;
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
