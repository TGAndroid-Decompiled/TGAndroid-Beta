package defpackage;

import android.animation.ValueAnimator;
public final class qk9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final bl9 b;

    public qk9(bl9 bl9Var, float f) {
        this.b = bl9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bl9 bl9Var = this.b;
        bl9Var.s0 = floatValue;
        bl9Var.r0 = (1.0f - floatValue) * this.a;
        bl9Var.invalidate();
    }
}
