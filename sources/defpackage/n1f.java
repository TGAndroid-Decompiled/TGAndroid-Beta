package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n1f extends AnimatorListenerAdapter {
    public final t42 a;
    public final vye b;
    public final o1f c;

    public n1f(o1f o1fVar, t42 t42Var, vye vyeVar) {
        this.c = o1fVar;
        this.a = t42Var;
        this.b = vyeVar;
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
            an.x1(this.b);
        }
    }
}
