package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class ey5 implements Animator.AnimatorListener {
    public final int E;
    public final pd9 F;
    public final iy5 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final pd9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public ey5(iy5 iy5Var, pd9 pd9Var, int i, float f, float f2, float f3, float f4, int i2, pd9 pd9Var2) {
        this.G = iy5Var;
        this.E = i2;
        this.F = pd9Var2;
        this.f = i;
        this.e = pd9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new ze0(this, (byte) 7));
        ofFloat.setTarget(pd9Var.a);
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
            pd9 pd9Var = this.F;
            iy5 iy5Var = this.G;
            if (i <= 0) {
                iy5Var.y.a(iy5Var.I, pd9Var);
            } else {
                iy5Var.a.add(pd9Var.a);
                this.n = true;
                if (i > 0) {
                    iy5Var.I.post(new pv4(iy5Var, this, i));
                }
            }
            View view = iy5Var.N;
            View view2 = pd9Var.a;
            if (view == view2 && view2 == view) {
                iy5Var.N = null;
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
