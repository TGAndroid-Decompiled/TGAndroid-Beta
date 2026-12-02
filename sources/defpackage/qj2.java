package defpackage;

import android.animation.Animator;
public final class qj2 implements Animator.AnimatorListener {
    public final rj2 a;
    public final tj2 b;

    public qj2(tj2 tj2Var, rj2 rj2Var) {
        this.b = tj2Var;
        this.a = rj2Var;
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
        tj2 tj2Var = this.b;
        rj2 rj2Var = this.a;
        tj2Var.a(1.0f, rj2Var, true);
        rj2Var.k = rj2Var.e;
        rj2Var.l = rj2Var.f;
        rj2Var.m = rj2Var.g;
        rj2Var.a((rj2Var.j + 1) % rj2Var.i.length);
        if (tj2Var.f) {
            tj2Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (rj2Var.n) {
                rj2Var.n = false;
                return;
            }
            return;
        }
        tj2Var.e += 1.0f;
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
