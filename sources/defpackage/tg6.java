package defpackage;

import android.animation.ValueAnimator;
public final class tg6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ak6 b;

    public tg6(ak6 ak6Var, byte b) {
        this.a = b;
        this.b = ak6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ak6Var.c.setAlpha(floatValue);
                ak6Var.c.setTranslationY((1.0f - floatValue) * hl.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ak6Var.c.setAlpha(floatValue2);
                ak6Var.c.setTranslationY((1.0f - floatValue2) * hl.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                ak6Var.W.setScaleX(f);
                ak6Var.W.setScaleY(f);
                ak6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
