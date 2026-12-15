package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d2d extends AnimatorListenerAdapter {
    public final b32 a;
    public final q2d b;
    public final e2d c;

    public d2d(e2d e2dVar, b32 b32Var, q2d q2dVar) {
        this.c = e2dVar;
        this.a = b32Var;
        this.b = q2dVar;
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
