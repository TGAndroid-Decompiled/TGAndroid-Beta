package defpackage;

import android.animation.Animator;
public final class ij2 implements Animator.AnimatorListener {
    public final jj2 a;
    public final lj2 b;

    public ij2(lj2 lj2Var, jj2 jj2Var) {
        this.b = lj2Var;
        this.a = jj2Var;
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
        lj2 lj2Var = this.b;
        jj2 jj2Var = this.a;
        lj2Var.a(1.0f, jj2Var, true);
        jj2Var.k = jj2Var.e;
        jj2Var.l = jj2Var.f;
        jj2Var.m = jj2Var.g;
        jj2Var.a((jj2Var.j + 1) % jj2Var.i.length);
        if (lj2Var.f) {
            lj2Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (jj2Var.n) {
                jj2Var.n = false;
                return;
            }
            return;
        }
        lj2Var.e += 1.0f;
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
