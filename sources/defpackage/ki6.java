package defpackage;

import android.animation.ValueAnimator;
public final class ki6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rl6 b;

    public ki6(rl6 rl6Var, byte b) {
        this.a = b;
        this.b = rl6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl6Var.c.setAlpha(floatValue);
                rl6Var.c.setTranslationY((1.0f - floatValue) * ol.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl6Var.c.setAlpha(floatValue2);
                rl6Var.c.setTranslationY((1.0f - floatValue2) * ol.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                rl6Var.W.setScaleX(f);
                rl6Var.W.setScaleY(f);
                rl6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
