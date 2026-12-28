package defpackage;

import android.animation.ValueAnimator;
public final class kc9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final vc9 b;

    public kc9(vc9 vc9Var, float f) {
        this.b = vc9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        vc9 vc9Var = this.b;
        vc9Var.s0 = floatValue;
        vc9Var.r0 = (1.0f - floatValue) * this.a;
        vc9Var.invalidate();
    }
}
