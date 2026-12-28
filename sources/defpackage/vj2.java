package defpackage;

import android.animation.Animator;
public final class vj2 implements Animator.AnimatorListener {
    public final wj2 a;
    public final yj2 b;

    public vj2(yj2 yj2Var, wj2 wj2Var) {
        this.b = yj2Var;
        this.a = wj2Var;
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
        yj2 yj2Var = this.b;
        wj2 wj2Var = this.a;
        yj2Var.a(1.0f, wj2Var, true);
        wj2Var.k = wj2Var.e;
        wj2Var.l = wj2Var.f;
        wj2Var.m = wj2Var.g;
        wj2Var.a((wj2Var.j + 1) % wj2Var.i.length);
        if (yj2Var.f) {
            yj2Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (wj2Var.n) {
                wj2Var.n = false;
                return;
            }
            return;
        }
        yj2Var.e += 1.0f;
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
