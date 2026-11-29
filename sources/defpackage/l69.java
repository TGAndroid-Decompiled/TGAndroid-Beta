package defpackage;

import android.animation.ValueAnimator;
public final class l69 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final x69 b;

    public l69(x69 x69Var, float f) {
        this.b = x69Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        x69 x69Var = this.b;
        x69Var.p0 = floatValue;
        x69Var.o0 = (1.0f - floatValue) * this.a;
        x69Var.invalidate();
    }
}
