package defpackage;

import android.animation.Animator;
public final class lk2 implements Animator.AnimatorListener {
    public final mk2 a;
    public final ok2 b;

    public lk2(ok2 ok2Var, mk2 mk2Var) {
        this.b = ok2Var;
        this.a = mk2Var;
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
        ok2 ok2Var = this.b;
        mk2 mk2Var = this.a;
        ok2Var.a(1.0f, mk2Var, true);
        mk2Var.k = mk2Var.e;
        mk2Var.l = mk2Var.f;
        mk2Var.m = mk2Var.g;
        mk2Var.a((mk2Var.j + 1) % mk2Var.i.length);
        if (ok2Var.f) {
            ok2Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (mk2Var.n) {
                mk2Var.n = false;
                return;
            }
            return;
        }
        ok2Var.e += 1.0f;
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
