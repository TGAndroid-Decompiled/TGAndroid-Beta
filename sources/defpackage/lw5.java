package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class lw5 implements Animator.AnimatorListener {
    public final int E;
    public final ub9 F;
    public final pw5 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final ub9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public lw5(pw5 pw5Var, ub9 ub9Var, int i, float f, float f2, float f3, float f4, int i2, ub9 ub9Var2) {
        this.G = pw5Var;
        this.E = i2;
        this.F = ub9Var2;
        this.f = i;
        this.e = ub9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new ce0(this, (byte) 7));
        ofFloat.setTarget(ub9Var.a);
        ofFloat.addListener(this);
        this.y = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.x) {
            this.e.q(true);
        }
        this.x = true;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.y = 1.0f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (!this.w) {
            int i = this.E;
            ub9 ub9Var = this.F;
            pw5 pw5Var = this.G;
            if (i <= 0) {
                pw5Var.y.a(pw5Var.I, ub9Var);
            } else {
                pw5Var.a.add(ub9Var.a);
                this.n = true;
                if (i > 0) {
                    pw5Var.I.post(new zt4(pw5Var, this, i));
                }
            }
            View view = pw5Var.N;
            View view2 = ub9Var.a;
            if (view == view2 && view2 == view) {
                pw5Var.N = null;
            }
        }
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override
    public final void onAnimationStart(Animator animator) {
    }
}
