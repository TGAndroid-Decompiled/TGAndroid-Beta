package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sx0 extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final xw0 c;
    public final cy0 d;

    public sx0(cy0 cy0Var, int i, int i2, xw0 xw0Var) {
        this.d = cy0Var;
        this.a = i;
        this.b = i2;
        this.c = xw0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = en2.f(1.0f, this.a, this.b);
        cy0 cy0Var = this.d;
        cy0Var.V = f;
        cy0Var.h();
        by0 by0Var = cy0Var.f;
        by0Var.invalidate();
        zx0 zx0Var = cy0Var.b0;
        zx0Var.setBackgroundColor(cy0Var.V);
        xw0 xw0Var = this.c;
        xw0Var.j(zx0Var, 1.0f);
        cy0Var.a = xw0Var.b(ave.rj);
        by0Var.invalidate();
    }
}
