package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p0g extends AnimatorListenerAdapter {
    public final s12 a;
    public final b1g b;
    public final q0g c;

    public p0g(q0g q0gVar, s12 s12Var, b1g b1gVar) {
        this.c = q0gVar;
        this.a = s12Var;
        this.b = b1gVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.c.a(false);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.a(true);
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            pm.x1(this.b);
        }
    }
}
