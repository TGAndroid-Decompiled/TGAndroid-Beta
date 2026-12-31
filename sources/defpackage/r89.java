package defpackage;

import android.animation.ValueAnimator;
public final class r89 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final c99 b;

    public r89(c99 c99Var, float f) {
        this.b = c99Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c99 c99Var = this.b;
        c99Var.s0 = floatValue;
        c99Var.r0 = (1.0f - floatValue) * this.a;
        c99Var.invalidate();
    }
}
