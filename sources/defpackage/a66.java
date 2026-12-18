package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class a66 implements Animator.AnimatorListener {
    public final int H;
    public final co9 I;
    public final e66 J;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final co9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public a66(e66 e66Var, co9 co9Var, int i, float f, float f2, float f3, float f4, int i2, co9 co9Var2) {
        this.J = e66Var;
        this.H = i2;
        this.I = co9Var2;
        this.f = i;
        this.e = co9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new wf0(this, (byte) 6));
        ofFloat.setTarget(co9Var.a);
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
            co9 co9Var = this.I;
            e66 e66Var = this.J;
            if (i <= 0) {
                e66Var.y.a(e66Var.L, co9Var);
            } else {
                e66Var.a.add(co9Var.a);
                this.n = true;
                if (i > 0) {
                    e66Var.L.post(new a15(e66Var, this, i));
                }
            }
            View view = e66Var.Q;
            View view2 = co9Var.a;
            if (view == view2 && view2 == view) {
                e66Var.Q = null;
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
