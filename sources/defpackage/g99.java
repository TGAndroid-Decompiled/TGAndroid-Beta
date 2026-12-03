package defpackage;

import android.animation.ValueAnimator;
public final class g99 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final s99 b;

    public g99(s99 s99Var, float f) {
        this.b = s99Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        s99 s99Var = this.b;
        s99Var.p0 = floatValue;
        s99Var.o0 = (1.0f - floatValue) * this.a;
        s99Var.invalidate();
    }
}
