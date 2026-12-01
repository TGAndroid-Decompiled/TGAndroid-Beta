package defpackage;

import android.animation.ValueAnimator;
public final class n89 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final y89 b;

    public n89(y89 y89Var, float f) {
        this.b = y89Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        y89 y89Var = this.b;
        y89Var.p0 = floatValue;
        y89Var.o0 = (1.0f - floatValue) * this.a;
        y89Var.invalidate();
    }
}
