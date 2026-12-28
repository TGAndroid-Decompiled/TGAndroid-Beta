package defpackage;

import android.animation.ValueAnimator;
public final class gl6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final po6 b;

    public gl6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po6Var.c.setAlpha(floatValue);
                po6Var.c.setTranslationY((1.0f - floatValue) * nm.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po6Var.c.setAlpha(floatValue2);
                po6Var.c.setTranslationY((1.0f - floatValue2) * nm.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                po6Var.Z.setScaleX(f);
                po6Var.Z.setScaleY(f);
                po6Var.Z.setAlpha(floatValue3);
                return;
        }
    }
}
