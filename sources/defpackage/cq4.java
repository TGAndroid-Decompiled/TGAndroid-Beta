package defpackage;

import android.animation.ValueAnimator;
public final class cq4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eq4 b;

    public cq4(eq4 eq4Var, byte b) {
        this.a = b;
        this.b = eq4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eq4 eq4Var = this.b;
        switch (b) {
            case 0:
                eq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eq4Var.invalidate();
                return;
            case 1:
                eq4Var.getClass();
                eq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                eq4Var.invalidate();
                return;
            default:
                eq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eq4Var.invalidate();
                return;
        }
    }
}
