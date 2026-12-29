package defpackage;

import android.animation.ValueAnimator;
public final class bm6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kp6 b;

    public bm6(kp6 kp6Var, byte b) {
        this.a = b;
        this.b = kp6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kp6 kp6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kp6Var.c.setAlpha(floatValue);
                kp6Var.c.setTranslationY((1.0f - floatValue) * nm.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kp6Var.c.setAlpha(floatValue2);
                kp6Var.c.setTranslationY((1.0f - floatValue2) * nm.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                kp6Var.Z.setScaleX(f);
                kp6Var.Z.setScaleY(f);
                kp6Var.Z.setAlpha(floatValue3);
                return;
        }
    }
}
