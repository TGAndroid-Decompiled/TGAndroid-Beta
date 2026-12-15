package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class tj4 implements pf9, qf9 {
    public final dk4 a;

    public tj4(dk4 dk4Var) {
        this.a = dk4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        dk4 dk4Var = this.a;
        if (dk4Var.K.b() && !dk4Var.n && dk4Var.K.f((bk4) view)) {
            dk4Var.G.i1(true);
            return true;
        }
        return false;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        yj4 yj4Var;
        dk4 dk4Var = this.a;
        if (dk4Var.K.b()) {
            bk4 bk4Var = (bk4) view;
            if (dk4Var.n) {
                if (i != 0) {
                    int M = bm.M(6.0f);
                    RectF rectF = bk4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        dk4Var.K.v(bk4Var.b.a);
                    }
                }
            } else if (i == dk4Var.L && (yj4Var = dk4Var.K) != null) {
                yj4Var.d();
            } else {
                dk4Var.i(bk4Var.b, i);
            }
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
