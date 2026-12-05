package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lx0 extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final qw0 c;
    public final vx0 d;

    public lx0(vx0 vx0Var, int i, int i2, qw0 qw0Var) {
        this.d = vx0Var;
        this.a = i;
        this.b = i2;
        this.c = qw0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = mo2.f(1.0f, this.a, this.b);
        vx0 vx0Var = this.d;
        vx0Var.S = f;
        vx0Var.h();
        ux0 ux0Var = vx0Var.f;
        ux0Var.invalidate();
        sx0 sx0Var = vx0Var.Y;
        sx0Var.setBackgroundColor(vx0Var.S);
        qw0 qw0Var = this.c;
        qw0Var.b(sx0Var, 1.0f);
        vx0Var.a = qw0Var.a(lvb.zj);
        ux0Var.invalidate();
    }
}
