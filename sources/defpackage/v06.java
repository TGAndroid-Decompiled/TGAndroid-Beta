package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class v06 implements Animator.AnimatorListener {
    public final int E;
    public final fh9 F;
    public final z06 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final fh9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public v06(z06 z06Var, fh9 fh9Var, int i, float f, float f2, float f3, float f4, int i2, fh9 fh9Var2) {
        this.G = z06Var;
        this.E = i2;
        this.F = fh9Var2;
        this.f = i;
        this.e = fh9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 7));
        ofFloat.setTarget(fh9Var.a);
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
            fh9 fh9Var = this.F;
            z06 z06Var = this.G;
            if (i <= 0) {
                z06Var.y.a(z06Var.I, fh9Var);
            } else {
                z06Var.a.add(fh9Var.a);
                this.n = true;
                if (i > 0) {
                    z06Var.I.post(new ww4(z06Var, this, i));
                }
            }
            View view = z06Var.N;
            View view2 = fh9Var.a;
            if (view == view2 && view2 == view) {
                z06Var.N = null;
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
