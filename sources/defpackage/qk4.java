package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class qk4 implements ze9, af9 {
    public final bl4 a;

    public qk4(bl4 bl4Var) {
        this.a = bl4Var;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        vk4 vk4Var;
        bl4 bl4Var = this.a;
        if (bl4Var.N.c()) {
            yk4 yk4Var = (yk4) view;
            if (bl4Var.n) {
                if (i != 0) {
                    int M = nm.M(6.0f);
                    RectF rectF = yk4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        bl4Var.N.i(yk4Var.b.a);
                    }
                }
            } else if (i == bl4Var.O && (vk4Var = bl4Var.N) != null) {
                vk4Var.f();
            } else {
                bl4Var.i(yk4Var.b, i);
            }
        }
    }

    @Override
    public final boolean f(int i, View view) {
        bl4 bl4Var = this.a;
        if (bl4Var.N.c() && !bl4Var.n && bl4Var.N.g((yk4) view)) {
            bl4Var.J.j1(true);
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
