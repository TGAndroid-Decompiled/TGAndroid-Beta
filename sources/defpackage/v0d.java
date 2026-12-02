package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v0d extends AnimatorListenerAdapter {
    public final w22 a;
    public final fyc b;
    public final w0d c;

    public v0d(w0d w0dVar, w22 w22Var, fyc fycVar) {
        this.c = w0dVar;
        this.a = w22Var;
        this.b = fycVar;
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
