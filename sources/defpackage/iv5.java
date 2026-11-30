package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class iv5 implements Animator.AnimatorListener {
    public final int E;
    public final na9 F;
    public final mv5 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final na9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public iv5(mv5 mv5Var, na9 na9Var, int i, float f, float f2, float f3, float f4, int i2, na9 na9Var2) {
        this.G = mv5Var;
        this.E = i2;
        this.F = na9Var2;
        this.f = i;
        this.e = na9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new ce0(this, (byte) 7));
        ofFloat.setTarget(na9Var.a);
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
            na9 na9Var = this.F;
            mv5 mv5Var = this.G;
            if (i <= 0) {
                mv5Var.y.a(mv5Var.I, na9Var);
            } else {
                mv5Var.a.add(na9Var.a);
                this.n = true;
                if (i > 0) {
                    mv5Var.I.post(new ut4(mv5Var, this, i));
                }
            }
            View view = mv5Var.N;
            View view2 = na9Var.a;
            if (view == view2 && view2 == view) {
                mv5Var.N = null;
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
