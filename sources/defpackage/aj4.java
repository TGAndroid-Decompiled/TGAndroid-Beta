package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class aj4 implements id9, jd9 {
    public final kj4 a;

    public aj4(kj4 kj4Var) {
        this.a = kj4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        kj4 kj4Var = this.a;
        if (kj4Var.K.b() && !kj4Var.n && kj4Var.K.f((ij4) view)) {
            kj4Var.G.h1(true);
            return true;
        }
        return false;
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        fj4 fj4Var;
        kj4 kj4Var = this.a;
        if (kj4Var.K.b()) {
            ij4 ij4Var = (ij4) view;
            if (kj4Var.n) {
                if (i != 0) {
                    int M = pl.M(6.0f);
                    RectF rectF = ij4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        kj4Var.K.j(ij4Var.b.a);
                    }
                }
            } else if (i == kj4Var.L && (fj4Var = kj4Var.K) != null) {
                fj4Var.e();
            } else {
                kj4Var.i(ij4Var.b, i);
            }
        }
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
