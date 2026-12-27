package defpackage;

import android.animation.Animator;
public final class jm2 implements Animator.AnimatorListener {
    public final km2 a;
    public final mm2 b;

    public jm2(mm2 mm2Var, km2 km2Var) {
        this.b = mm2Var;
        this.a = km2Var;
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
        mm2 mm2Var = this.b;
        km2 km2Var = this.a;
        mm2Var.a(1.0f, km2Var, true);
        km2Var.k = km2Var.e;
        km2Var.l = km2Var.f;
        km2Var.m = km2Var.g;
        km2Var.a((km2Var.j + 1) % km2Var.i.length);
        if (mm2Var.f) {
            mm2Var.f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            if (km2Var.n) {
                km2Var.n = false;
                return;
            }
            return;
        }
        mm2Var.e += 1.0f;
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
