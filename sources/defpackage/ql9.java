package defpackage;

import android.animation.ValueAnimator;
public final class ql9 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final bm9 b;

    public ql9(bm9 bm9Var, float f) {
        this.b = bm9Var;
        this.a = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bm9 bm9Var = this.b;
        bm9Var.s0 = floatValue;
        bm9Var.r0 = (1.0f - floatValue) * this.a;
        bm9Var.invalidate();
    }
}
