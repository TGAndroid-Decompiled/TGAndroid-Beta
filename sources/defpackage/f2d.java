package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f2d extends AnimatorListenerAdapter {
    public final b32 a;
    public final t2d b;
    public final g2d c;

    public f2d(g2d g2dVar, b32 b32Var, t2d t2dVar) {
        this.c = g2dVar;
        this.a = b32Var;
        this.b = t2dVar;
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
            bm.w1(this.b);
        }
    }
}
