package defpackage;

import android.animation.ValueAnimator;
public final class vc9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final gd9 b;

    public vc9(gd9 gd9Var, float f) {
        this.b = gd9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        gd9 gd9Var = this.b;
        gd9Var.p0 = floatValue;
        gd9Var.o0 = (1.0f - floatValue) * this.a;
        gd9Var.invalidate();
    }
}
