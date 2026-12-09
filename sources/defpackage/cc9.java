package defpackage;

import android.animation.ValueAnimator;
public final class cc9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final nc9 b;

    public cc9(nc9 nc9Var, float f) {
        this.b = nc9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        nc9 nc9Var = this.b;
        nc9Var.p0 = floatValue;
        nc9Var.o0 = (1.0f - floatValue) * this.a;
        nc9Var.invalidate();
    }
}
