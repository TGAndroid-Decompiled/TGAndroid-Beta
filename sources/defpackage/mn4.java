package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class mn4 implements qm9, rm9 {
    public final wn4 a;

    public mn4(wn4 wn4Var) {
        this.a = wn4Var;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final boolean d(int i, View view) {
        wn4 wn4Var = this.a;
        if (wn4Var.N.b() && !wn4Var.n && wn4Var.N.f((un4) view)) {
            wn4Var.J.i1(true);
            return true;
        }
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        rn4 rn4Var;
        wn4 wn4Var = this.a;
        if (wn4Var.N.b()) {
            un4 un4Var = (un4) view;
            if (wn4Var.n) {
                if (i != 0) {
                    int M = cm.M(6.0f);
                    RectF rectF = un4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        wn4Var.N.j(un4Var.b.a);
                    }
                }
            } else if (i == wn4Var.O && (rn4Var = wn4Var.N) != null) {
                rn4Var.e();
            } else {
                wn4Var.i(un4Var.b, i);
            }
        }
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
