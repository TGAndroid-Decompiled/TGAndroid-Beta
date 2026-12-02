package defpackage;

import android.animation.ValueAnimator;
public final class li6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sl6 b;

    public li6(sl6 sl6Var, byte b) {
        this.a = b;
        this.b = sl6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sl6Var.c.setAlpha(floatValue);
                sl6Var.c.setTranslationY((1.0f - floatValue) * ol.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sl6Var.c.setAlpha(floatValue2);
                sl6Var.c.setTranslationY((1.0f - floatValue2) * ol.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                sl6Var.W.setScaleX(f);
                sl6Var.W.setScaleY(f);
                sl6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
