package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class i76 implements Animator.AnimatorListener {
    public final int H;
    public final vp9 I;
    public final m76 J;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final vp9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public i76(m76 m76Var, vp9 vp9Var, int i, float f, float f2, float f3, float f4, int i2, vp9 vp9Var2) {
        this.J = m76Var;
        this.H = i2;
        this.I = vp9Var2;
        this.f = i;
        this.e = vp9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new xg0(this, (byte) 6));
        ofFloat.setTarget(vp9Var.a);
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
            vp9 vp9Var = this.I;
            m76 m76Var = this.J;
            if (i <= 0) {
                m76Var.y.a(m76Var.L, vp9Var);
            } else {
                m76Var.a.add(vp9Var.a);
                this.n = true;
                if (i > 0) {
                    m76Var.L.post(new f25(m76Var, this, i));
                }
            }
            View view = m76Var.Q;
            View view2 = vp9Var.a;
            if (view == view2 && view2 == view) {
                m76Var.Q = null;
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
