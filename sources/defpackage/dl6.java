package defpackage;

import android.animation.ValueAnimator;
public final class dl6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ko6 b;

    public dl6(ko6 ko6Var, byte b) {
        this.a = b;
        this.b = ko6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko6Var.c.setAlpha(floatValue);
                ko6Var.c.setTranslationY((1.0f - floatValue) * bm.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko6Var.c.setAlpha(floatValue2);
                ko6Var.c.setTranslationY((1.0f - floatValue2) * bm.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                ko6Var.W.setScaleX(f);
                ko6Var.W.setScaleY(f);
                ko6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
