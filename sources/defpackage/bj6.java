package defpackage;

import android.animation.ValueAnimator;
public final class bj6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final im6 b;

    public bj6(im6 im6Var, byte b) {
        this.a = b;
        this.b = im6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        im6 im6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im6Var.c.setAlpha(floatValue);
                im6Var.c.setTranslationY((1.0f - floatValue) * ul.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im6Var.c.setAlpha(floatValue2);
                im6Var.c.setTranslationY((1.0f - floatValue2) * ul.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                im6Var.W.setScaleX(f);
                im6Var.W.setScaleY(f);
                im6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
