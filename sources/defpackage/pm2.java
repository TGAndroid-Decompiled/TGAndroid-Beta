package defpackage;

import android.animation.Animator;
public final class pm2 implements Animator.AnimatorListener {
    public final qm2 a;
    public final sm2 b;

    public pm2(sm2 sm2Var, qm2 qm2Var) {
        this.b = sm2Var;
        this.a = qm2Var;
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
        sm2 sm2Var = this.b;
        qm2 qm2Var = this.a;
        sm2Var.a(1.0f, qm2Var, true);
        qm2Var.k = qm2Var.e;
        qm2Var.l = qm2Var.f;
        qm2Var.m = qm2Var.g;
        qm2Var.a((qm2Var.j + 1) % qm2Var.i.length);
        if (sm2Var.f) {
            sm2Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (qm2Var.n) {
                qm2Var.n = false;
                return;
            }
            return;
        }
        sm2Var.e += 1.0f;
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
