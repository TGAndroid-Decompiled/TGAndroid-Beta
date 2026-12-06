package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p2d extends AnimatorListenerAdapter {
    public final b32 a;
    public final c0d b;
    public final q2d c;

    public p2d(q2d q2dVar, b32 b32Var, c0d c0dVar) {
        this.c = q2dVar;
        this.a = b32Var;
        this.b = c0dVar;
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
            ul.v1(this.b);
        }
    }
}
