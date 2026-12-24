package defpackage;

import android.animation.ValueAnimator;
public final class sl6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cp6 b;

    public sl6(cp6 cp6Var, byte b) {
        this.a = b;
        this.b = cp6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cp6 cp6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cp6Var.c.setAlpha(floatValue);
                cp6Var.c.setTranslationY((1.0f - floatValue) * bm.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cp6Var.c.setAlpha(floatValue2);
                cp6Var.c.setTranslationY((1.0f - floatValue2) * bm.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                cp6Var.W.setScaleX(f);
                cp6Var.W.setScaleY(f);
                cp6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
