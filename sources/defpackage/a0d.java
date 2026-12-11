package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a0d extends AnimatorListenerAdapter {
    public final b32 a;
    public final m0d b;
    public final b0d c;

    public a0d(b0d b0dVar, b32 b32Var, m0d m0dVar) {
        this.c = b0dVar;
        this.a = b32Var;
        this.b = m0dVar;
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
            am.w1(this.b);
        }
    }
}
