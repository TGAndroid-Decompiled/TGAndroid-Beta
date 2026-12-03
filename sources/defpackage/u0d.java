package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u0d extends AnimatorListenerAdapter {
    public final w22 a;
    public final eyc b;
    public final v0d c;

    public u0d(v0d v0dVar, w22 w22Var, eyc eycVar) {
        this.c = v0dVar;
        this.a = w22Var;
        this.b = eycVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.c.b();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.b();
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            ol.u1(this.b);
        }
    }
}
