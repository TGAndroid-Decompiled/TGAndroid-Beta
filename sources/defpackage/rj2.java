package defpackage;

import android.animation.Animator;
public final class rj2 implements Animator.AnimatorListener {
    public final sj2 a;
    public final uj2 b;

    public rj2(uj2 uj2Var, sj2 sj2Var) {
        this.b = uj2Var;
        this.a = sj2Var;
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
        uj2 uj2Var = this.b;
        sj2 sj2Var = this.a;
        uj2Var.a(1.0f, sj2Var, true);
        sj2Var.k = sj2Var.e;
        sj2Var.l = sj2Var.f;
        sj2Var.m = sj2Var.g;
        sj2Var.a((sj2Var.j + 1) % sj2Var.i.length);
        if (uj2Var.f) {
            uj2Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (sj2Var.n) {
                sj2Var.n = false;
                return;
            }
            return;
        }
        uj2Var.e += 1.0f;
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
