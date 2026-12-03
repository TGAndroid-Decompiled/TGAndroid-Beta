package defpackage;

import android.animation.ValueAnimator;
public final class f99 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final q99 b;

    public f99(q99 q99Var, float f) {
        this.b = q99Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        q99 q99Var = this.b;
        q99Var.p0 = floatValue;
        q99Var.o0 = (1.0f - floatValue) * this.a;
        q99Var.invalidate();
    }
}
