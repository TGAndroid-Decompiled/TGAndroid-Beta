package defpackage;

import android.animation.ValueAnimator;
public final class d08 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i18 b;

    public d08(i18 i18Var, byte b) {
        this.a = b;
        this.b = i18Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i18 i18Var = this.b;
        switch (b) {
            case 0:
                i18Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                i18Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i18Var.R1 = floatValue;
                i18Var.P1.setTransitionProgress(floatValue);
                return;
        }
    }
}
