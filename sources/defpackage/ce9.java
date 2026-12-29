package defpackage;

import android.animation.ValueAnimator;
public final class ce9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final ne9 b;

    public ce9(ne9 ne9Var, float f) {
        this.b = ne9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ne9 ne9Var = this.b;
        ne9Var.s0 = floatValue;
        ne9Var.r0 = (1.0f - floatValue) * this.a;
        ne9Var.invalidate();
    }
}
