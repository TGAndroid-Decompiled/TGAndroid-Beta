package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class u06 implements Animator.AnimatorListener {
    public final int E;
    public final eh9 F;
    public final y06 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final eh9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public u06(y06 y06Var, eh9 eh9Var, int i, float f, float f2, float f3, float f4, int i2, eh9 eh9Var2) {
        this.G = y06Var;
        this.E = i2;
        this.F = eh9Var2;
        this.f = i;
        this.e = eh9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 7));
        ofFloat.setTarget(eh9Var.a);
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
            eh9 eh9Var = this.F;
            y06 y06Var = this.G;
            if (i <= 0) {
                y06Var.y.a(y06Var.I, eh9Var);
            } else {
                y06Var.a.add(eh9Var.a);
                this.n = true;
                if (i > 0) {
                    y06Var.I.post(new vw4(y06Var, this, i));
                }
            }
            View view = y06Var.N;
            View view2 = eh9Var.a;
            if (view == view2 && view2 == view) {
                y06Var.N = null;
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
