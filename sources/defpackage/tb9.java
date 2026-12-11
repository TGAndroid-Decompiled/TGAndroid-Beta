package defpackage;

import android.animation.ValueAnimator;
public final class tb9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final ec9 b;

    public tb9(ec9 ec9Var, float f) {
        this.b = ec9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ec9 ec9Var = this.b;
        ec9Var.p0 = floatValue;
        ec9Var.o0 = (1.0f - floatValue) * this.a;
        ec9Var.invalidate();
    }
}
