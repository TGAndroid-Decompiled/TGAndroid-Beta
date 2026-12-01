package defpackage;

import android.animation.ValueAnimator;
public final class k89 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final w89 b;

    public k89(w89 w89Var, float f) {
        this.b = w89Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        w89 w89Var = this.b;
        w89Var.p0 = floatValue;
        w89Var.o0 = (1.0f - floatValue) * this.a;
        w89Var.invalidate();
    }
}
