package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class j16 implements Animator.AnimatorListener {
    public final int H;
    public final ci9 I;
    public final n16 J;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final ci9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public j16(n16 n16Var, ci9 ci9Var, int i, float f, float f2, float f3, float f4, int i2, ci9 ci9Var2) {
        this.J = n16Var;
        this.H = i2;
        this.I = ci9Var2;
        this.f = i;
        this.e = ci9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new bg0(this, (byte) 6));
        ofFloat.setTarget(ci9Var.a);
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
            int i = this.H;
            ci9 ci9Var = this.I;
            n16 n16Var = this.J;
            if (i <= 0) {
                n16Var.y.a(n16Var.L, ci9Var);
            } else {
                n16Var.a.add(ci9Var.a);
                this.n = true;
                if (i > 0) {
                    n16Var.L.post(new ay4(n16Var, this, i));
                }
            }
            View view = n16Var.Q;
            View view2 = ci9Var.a;
            if (view == view2 && view2 == view) {
                n16Var.Q = null;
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
