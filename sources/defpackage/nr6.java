package defpackage;

import android.animation.ValueAnimator;
public final class nr6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xu6 b;

    public nr6(xu6 xu6Var, byte b) {
        this.a = b;
        this.b = xu6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xu6 xu6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xu6Var.c.setAlpha(floatValue);
                xu6Var.c.setTranslationY((1.0f - floatValue) * an.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xu6Var.c.setAlpha(floatValue2);
                xu6Var.c.setTranslationY((1.0f - floatValue2) * an.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                xu6Var.Z.setScaleX(f);
                xu6Var.Z.setScaleY(f);
                xu6Var.Z.setAlpha(floatValue3);
                return;
        }
    }
}
