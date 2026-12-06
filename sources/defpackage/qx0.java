package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qx0 extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final vw0 c;
    public final ay0 d;

    public qx0(ay0 ay0Var, int i, int i2, vw0 vw0Var) {
        this.d = ay0Var;
        this.a = i;
        this.b = i2;
        this.c = vw0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = qo2.f(1.0f, this.a, this.b);
        ay0 ay0Var = this.d;
        ay0Var.S = f;
        ay0Var.i();
        zx0 zx0Var = ay0Var.f;
        zx0Var.invalidate();
        xx0 xx0Var = ay0Var.Y;
        xx0Var.setBackgroundColor(ay0Var.S);
        vw0 vw0Var = this.c;
        vw0Var.b(xx0Var, 1.0f);
        ay0Var.a = vw0Var.a(svb.xj);
        zx0Var.invalidate();
    }
}
