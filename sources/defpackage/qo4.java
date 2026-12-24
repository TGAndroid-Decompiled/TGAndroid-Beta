package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class qo4 implements jo9, ko9 {
    public final bp4 a;

    public qo4(bp4 bp4Var) {
        this.a = bp4Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final boolean d(int i, View view) {
        bp4 bp4Var = this.a;
        if (bp4Var.N.b() && !bp4Var.n && bp4Var.N.f((zo4) view)) {
            bp4Var.J.j1(true);
            return true;
        }
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        wo4 wo4Var;
        bp4 bp4Var = this.a;
        if (bp4Var.N.b()) {
            zo4 zo4Var = (zo4) view;
            if (bp4Var.n) {
                if (i != 0) {
                    int M = cn.M(6.0f);
                    RectF rectF = zo4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        bp4Var.N.i(zo4Var.b.a);
                    }
                }
            } else if (i == bp4Var.O && (wo4Var = bp4Var.N) != null) {
                wo4Var.e();
            } else {
                bp4Var.i(zo4Var.b, i);
            }
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
