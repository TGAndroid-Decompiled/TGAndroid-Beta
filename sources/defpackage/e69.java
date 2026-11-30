package defpackage;

import android.animation.ValueAnimator;
public final class e69 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final q69 b;

    public e69(q69 q69Var, float f) {
        this.b = q69Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        q69 q69Var = this.b;
        q69Var.p0 = floatValue;
        q69Var.o0 = (1.0f - floatValue) * this.a;
        q69Var.invalidate();
    }
}
