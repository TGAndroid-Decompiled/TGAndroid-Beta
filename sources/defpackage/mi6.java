package defpackage;

import android.animation.ValueAnimator;
public final class mi6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tl6 b;

    public mi6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl6Var.c.setAlpha(floatValue);
                tl6Var.c.setTranslationY((1.0f - floatValue) * pl.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl6Var.c.setAlpha(floatValue2);
                tl6Var.c.setTranslationY((1.0f - floatValue2) * pl.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                tl6Var.W.setScaleX(f);
                tl6Var.W.setScaleY(f);
                tl6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
