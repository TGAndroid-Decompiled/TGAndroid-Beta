package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class jx5 implements Animator.AnimatorListener {
    public final int E;
    public final zc9 F;
    public final nx5 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final zc9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public jx5(nx5 nx5Var, zc9 zc9Var, int i, float f, float f2, float f3, float f4, int i2, zc9 zc9Var2) {
        this.G = nx5Var;
        this.E = i2;
        this.F = zc9Var2;
        this.f = i;
        this.e = zc9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new me0(this, (byte) 7));
        ofFloat.setTarget(zc9Var.a);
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
            zc9 zc9Var = this.F;
            nx5 nx5Var = this.G;
            if (i <= 0) {
                nx5Var.y.a(nx5Var.I, zc9Var);
            } else {
                nx5Var.a.add(zc9Var.a);
                this.n = true;
                if (i > 0) {
                    nx5Var.I.post(new vu4(nx5Var, this, i));
                }
            }
            View view = nx5Var.N;
            View view2 = zc9Var.a;
            if (view == view2 && view2 == view) {
                nx5Var.N = null;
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
