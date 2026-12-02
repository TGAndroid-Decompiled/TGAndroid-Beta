package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kx0 extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final pw0 c;
    public final ux0 d;

    public kx0(ux0 ux0Var, int i, int i2, pw0 pw0Var) {
        this.d = ux0Var;
        this.a = i;
        this.b = i2;
        this.c = pw0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = lo2.f(1.0f, this.a, this.b);
        ux0 ux0Var = this.d;
        ux0Var.S = f;
        ux0Var.i();
        tx0 tx0Var = ux0Var.f;
        tx0Var.invalidate();
        rx0 rx0Var = ux0Var.Y;
        rx0Var.setBackgroundColor(ux0Var.S);
        pw0 pw0Var = this.c;
        pw0Var.b(rx0Var, 1.0f);
        ux0Var.a = pw0Var.a(xtb.zj);
        tx0Var.invalidate();
    }
}
