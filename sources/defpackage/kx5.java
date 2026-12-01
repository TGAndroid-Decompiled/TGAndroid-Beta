package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class kx5 implements Animator.AnimatorListener {
    public final int E;
    public final yc9 F;
    public final ox5 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final yc9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public kx5(ox5 ox5Var, yc9 yc9Var, int i, float f, float f2, float f3, float f4, int i2, yc9 yc9Var2) {
        this.G = ox5Var;
        this.E = i2;
        this.F = yc9Var2;
        this.f = i;
        this.e = yc9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new me0(this, (byte) 7));
        ofFloat.setTarget(yc9Var.a);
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
            yc9 yc9Var = this.F;
            ox5 ox5Var = this.G;
            if (i <= 0) {
                ox5Var.y.a(ox5Var.I, yc9Var);
            } else {
                ox5Var.a.add(yc9Var.a);
                this.n = true;
                if (i > 0) {
                    ox5Var.I.post(new wu4(ox5Var, this, i));
                }
            }
            View view = ox5Var.N;
            View view2 = yc9Var.a;
            if (view == view2 && view2 == view) {
                ox5Var.N = null;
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
