package defpackage;

import android.animation.ValueAnimator;
public final class bd9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final md9 b;

    public bd9(md9 md9Var, float f) {
        this.b = md9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        md9 md9Var = this.b;
        md9Var.p0 = floatValue;
        md9Var.o0 = (1.0f - floatValue) * this.a;
        md9Var.invalidate();
    }
}
