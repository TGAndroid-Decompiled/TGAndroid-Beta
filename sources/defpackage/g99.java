package defpackage;

import android.animation.ValueAnimator;
public final class g99 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final r99 b;

    public g99(r99 r99Var, float f) {
        this.b = r99Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        r99 r99Var = this.b;
        r99Var.p0 = floatValue;
        r99Var.o0 = (1.0f - floatValue) * this.a;
        r99Var.invalidate();
    }
}
