package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hz0 extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final my0 c;
    public final rz0 d;

    public hz0(rz0 rz0Var, int i, int i2, my0 my0Var) {
        this.d = rz0Var;
        this.a = i;
        this.b = i2;
        this.c = my0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = mr2.f(1.0f, this.a, this.b);
        rz0 rz0Var = this.d;
        rz0Var.V = f;
        rz0Var.h();
        qz0 qz0Var = rz0Var.f;
        qz0Var.invalidate();
        oz0 oz0Var = rz0Var.b0;
        oz0Var.setBackgroundColor(rz0Var.V);
        my0 my0Var = this.c;
        my0Var.b(oz0Var, 1.0f);
        rz0Var.a = my0Var.a(d7c.rj);
        qz0Var.invalidate();
    }
}
