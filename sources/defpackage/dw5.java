package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class dw5 implements Animator.AnimatorListener {
    public final int E;
    public final xa9 F;
    public final hw5 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final xa9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public dw5(hw5 hw5Var, xa9 xa9Var, int i, float f, float f2, float f3, float f4, int i2, xa9 xa9Var2) {
        this.G = hw5Var;
        this.E = i2;
        this.F = xa9Var2;
        this.f = i;
        this.e = xa9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new cf0(this, (byte) 7));
        ofFloat.setTarget(xa9Var.a);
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
            xa9 xa9Var = this.F;
            hw5 hw5Var = this.G;
            if (i <= 0) {
                hw5Var.y.a(hw5Var.I, xa9Var);
            } else {
                hw5Var.a.add(xa9Var.a);
                this.n = true;
                if (i > 0) {
                    hw5Var.I.post(new zt4(hw5Var, this, i));
                }
            }
            View view = hw5Var.N;
            View view2 = xa9Var.a;
            if (view == view2 && view2 == view) {
                hw5Var.N = null;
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
