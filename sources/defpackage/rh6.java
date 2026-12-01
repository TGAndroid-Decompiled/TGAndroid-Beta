package defpackage;

import android.animation.ValueAnimator;
public final class rh6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yk6 b;

    public rh6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk6Var.c.setAlpha(floatValue);
                yk6Var.c.setTranslationY((1.0f - floatValue) * gl.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk6Var.c.setAlpha(floatValue2);
                yk6Var.c.setTranslationY((1.0f - floatValue2) * gl.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                yk6Var.W.setScaleX(f);
                yk6Var.W.setScaleY(f);
                yk6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
