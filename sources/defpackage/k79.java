package defpackage;

import android.animation.ValueAnimator;
public final class k79 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final w79 b;

    public k79(w79 w79Var, float f) {
        this.b = w79Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        w79 w79Var = this.b;
        w79Var.p0 = floatValue;
        w79Var.o0 = (1.0f - floatValue) * this.a;
        w79Var.invalidate();
    }
}
