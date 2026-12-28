package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class i16 implements Animator.AnimatorListener {
    public final int H;
    public final kg9 I;
    public final m16 J;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final kg9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public i16(m16 m16Var, kg9 kg9Var, int i, float f, float f2, float f3, float f4, int i2, kg9 kg9Var2) {
        this.J = m16Var;
        this.H = i2;
        this.I = kg9Var2;
        this.f = i;
        this.e = kg9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new bg0(this, (byte) 6));
        ofFloat.setTarget(kg9Var.a);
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
            kg9 kg9Var = this.I;
            m16 m16Var = this.J;
            if (i <= 0) {
                m16Var.y.a(m16Var.L, kg9Var);
            } else {
                m16Var.a.add(kg9Var.a);
                this.n = true;
                if (i > 0) {
                    m16Var.L.post(new zx4(m16Var, this, i));
                }
            }
            View view = m16Var.Q;
            View view2 = kg9Var.a;
            if (view == view2 && view2 == view) {
                m16Var.Q = null;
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
