package defpackage;

import android.animation.ValueAnimator;
public final class gl6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final no6 b;

    public gl6(no6 no6Var, byte b) {
        this.a = b;
        this.b = no6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no6Var.c.setAlpha(floatValue);
                no6Var.c.setTranslationY((1.0f - floatValue) * bm.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no6Var.c.setAlpha(floatValue2);
                no6Var.c.setTranslationY((1.0f - floatValue2) * bm.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                no6Var.W.setScaleX(f);
                no6Var.W.setScaleY(f);
                no6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
