package defpackage;

import android.animation.ValueAnimator;
public final class g08 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l18 b;

    public g08(l18 l18Var, byte b) {
        this.a = b;
        this.b = l18Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l18 l18Var = this.b;
        switch (b) {
            case 0:
                l18Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                l18Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l18Var.R1 = floatValue;
                l18Var.P1.setTransitionProgress(floatValue);
                return;
        }
    }
}
