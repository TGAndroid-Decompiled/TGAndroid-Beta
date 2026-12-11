package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class hj4 implements ne9, oe9 {
    public final rj4 a;

    public hj4(rj4 rj4Var) {
        this.a = rj4Var;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        mj4 mj4Var;
        rj4 rj4Var = this.a;
        if (rj4Var.K.b()) {
            pj4 pj4Var = (pj4) view;
            if (rj4Var.n) {
                if (i != 0) {
                    int M = am.M(6.0f);
                    RectF rectF = pj4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        rj4Var.K.i(pj4Var.b.a);
                    }
                }
            } else if (i == rj4Var.L && (mj4Var = rj4Var.K) != null) {
                mj4Var.d();
            } else {
                rj4Var.i(pj4Var.b, i);
            }
        }
    }

    @Override
    public final boolean d(int i, View view) {
        rj4 rj4Var = this.a;
        if (rj4Var.K.b() && !rj4Var.n && rj4Var.K.f((pj4) view)) {
            rj4Var.G.i1(true);
            return true;
        }
        return false;
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
