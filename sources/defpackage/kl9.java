package defpackage;

import android.animation.ValueAnimator;
public final class kl9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final vl9 b;

    public kl9(vl9 vl9Var, float f) {
        this.b = vl9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        vl9 vl9Var = this.b;
        vl9Var.s0 = floatValue;
        vl9Var.r0 = (1.0f - floatValue) * this.a;
        vl9Var.invalidate();
    }
}
