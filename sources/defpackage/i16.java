package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class i16 implements Animator.AnimatorListener {
    public final int E;
    public final cj9 F;
    public final m16 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final cj9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public i16(m16 m16Var, cj9 cj9Var, int i, float f, float f2, float f3, float f4, int i2, cj9 cj9Var2) {
        this.G = m16Var;
        this.E = i2;
        this.F = cj9Var2;
        this.f = i;
        this.e = cj9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 6));
        ofFloat.setTarget(cj9Var.a);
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
            cj9 cj9Var = this.F;
            m16 m16Var = this.G;
            if (i <= 0) {
                m16Var.y.a(m16Var.I, cj9Var);
            } else {
                m16Var.a.add(cj9Var.a);
                this.n = true;
                if (i > 0) {
                    m16Var.I.post(new dx4(m16Var, this, i));
                }
            }
            View view = m16Var.N;
            View view2 = cj9Var.a;
            if (view == view2 && view2 == view) {
                m16Var.N = null;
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
