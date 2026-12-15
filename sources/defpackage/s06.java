package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class s06 implements Animator.AnimatorListener {
    public final int E;
    public final bh9 F;
    public final w06 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final bh9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public s06(w06 w06Var, bh9 bh9Var, int i, float f, float f2, float f3, float f4, int i2, bh9 bh9Var2) {
        this.G = w06Var;
        this.E = i2;
        this.F = bh9Var2;
        this.f = i;
        this.e = bh9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 7));
        ofFloat.setTarget(bh9Var.a);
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
            bh9 bh9Var = this.F;
            w06 w06Var = this.G;
            if (i <= 0) {
                w06Var.y.a(w06Var.I, bh9Var);
            } else {
                w06Var.a.add(bh9Var.a);
                this.n = true;
                if (i > 0) {
                    w06Var.I.post(new tw4(w06Var, this, i));
                }
            }
            View view = w06Var.N;
            View view2 = bh9Var.a;
            if (view == view2 && view2 == view) {
                w06Var.N = null;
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
