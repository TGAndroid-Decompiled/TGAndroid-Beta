package defpackage;

import android.animation.Animator;
public final class ji2 implements Animator.AnimatorListener {
    public final ki2 a;
    public final mi2 b;

    public ji2(mi2 mi2Var, ki2 ki2Var) {
        this.b = mi2Var;
        this.a = ki2Var;
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
        mi2 mi2Var = this.b;
        ki2 ki2Var = this.a;
        mi2Var.a(1.0f, ki2Var, true);
        ki2Var.k = ki2Var.e;
        ki2Var.l = ki2Var.f;
        ki2Var.m = ki2Var.g;
        ki2Var.a((ki2Var.j + 1) % ki2Var.i.length);
        if (mi2Var.f) {
            mi2Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (ki2Var.n) {
                ki2Var.n = false;
                return;
            }
            return;
        }
        mi2Var.e += 1.0f;
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        this.b.e = 0.0f;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
    }
}
