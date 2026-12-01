package defpackage;

import android.animation.ValueAnimator;
public final class o89 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final a99 b;

    public o89(a99 a99Var, float f) {
        this.b = a99Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        a99 a99Var = this.b;
        a99Var.p0 = floatValue;
        a99Var.o0 = (1.0f - floatValue) * this.a;
        a99Var.invalidate();
    }
}
