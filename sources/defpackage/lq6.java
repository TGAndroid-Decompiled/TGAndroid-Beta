package defpackage;

import android.animation.ValueAnimator;
public final class lq6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ut6 b;

    public lq6(ut6 ut6Var, byte b) {
        this.a = b;
        this.b = ut6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut6Var.c.setAlpha(floatValue);
                ut6Var.c.setTranslationY((1.0f - floatValue) * cm.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut6Var.c.setAlpha(floatValue2);
                ut6Var.c.setTranslationY((1.0f - floatValue2) * cm.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                ut6Var.Z.setScaleX(f);
                ut6Var.Z.setScaleY(f);
                ut6Var.Z.setAlpha(floatValue3);
                return;
        }
    }
}
