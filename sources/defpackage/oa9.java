package defpackage;

import android.animation.ValueAnimator;
public final class oa9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final za9 b;

    public oa9(za9 za9Var, float f) {
        this.b = za9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        za9 za9Var = this.b;
        za9Var.p0 = floatValue;
        za9Var.o0 = (1.0f - floatValue) * this.a;
        za9Var.invalidate();
    }
}
