package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class vj4 implements sf9, tf9 {
    public final fk4 a;

    public vj4(fk4 fk4Var) {
        this.a = fk4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        fk4 fk4Var = this.a;
        if (fk4Var.K.b() && !fk4Var.n && fk4Var.K.f((dk4) view)) {
            fk4Var.G.i1(true);
            return true;
        }
        return false;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        ak4 ak4Var;
        fk4 fk4Var = this.a;
        if (fk4Var.K.b()) {
            dk4 dk4Var = (dk4) view;
            if (fk4Var.n) {
                if (i != 0) {
                    int M = bm.M(6.0f);
                    RectF rectF = dk4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        fk4Var.K.v(dk4Var.b.a);
                    }
                }
            } else if (i == fk4Var.L && (ak4Var = fk4Var.K) != null) {
                ak4Var.d();
            } else {
                fk4Var.i(dk4Var.b, i);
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
