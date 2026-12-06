package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class uy5 implements Animator.AnimatorListener {
    public final int E;
    public final ef9 F;
    public final yy5 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final ef9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public uy5(yy5 yy5Var, ef9 ef9Var, int i, float f, float f2, float f3, float f4, int i2, ef9 ef9Var2) {
        this.G = yy5Var;
        this.E = i2;
        this.F = ef9Var2;
        this.f = i;
        this.e = ef9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new ff0(this, (byte) 7));
        ofFloat.setTarget(ef9Var.a);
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
            ef9 ef9Var = this.F;
            yy5 yy5Var = this.G;
            if (i <= 0) {
                yy5Var.y.a(yy5Var.I, ef9Var);
            } else {
                yy5Var.a.add(ef9Var.a);
                this.n = true;
                if (i > 0) {
                    yy5Var.I.post(new dw4(yy5Var, this, i));
                }
            }
            View view = yy5Var.N;
            View view2 = ef9Var.a;
            if (view == view2 && view2 == view) {
                yy5Var.N = null;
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
