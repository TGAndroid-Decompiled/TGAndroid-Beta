package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class iz0 extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final ny0 c;
    public final sz0 d;

    public iz0(sz0 sz0Var, int i, int i2, ny0 ny0Var) {
        this.d = sz0Var;
        this.a = i;
        this.b = i2;
        this.c = ny0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = or2.f(1.0f, this.a, this.b);
        sz0 sz0Var = this.d;
        sz0Var.V = f;
        sz0Var.h();
        rz0 rz0Var = sz0Var.f;
        rz0Var.invalidate();
        pz0 pz0Var = sz0Var.b0;
        pz0Var.setBackgroundColor(sz0Var.V);
        ny0 ny0Var = this.c;
        ny0Var.b(pz0Var, 1.0f);
        sz0Var.a = ny0Var.a(l8c.rj);
        rz0Var.invalidate();
    }
}
