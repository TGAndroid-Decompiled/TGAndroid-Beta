package defpackage;

import android.animation.ValueAnimator;
public final class e68 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l78 b;

    public e68(l78 l78Var, byte b) {
        this.a = b;
        this.b = l78Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                l78Var.W1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                l78Var.W1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l78Var.E1 = floatValue;
                l78Var.C1.setTransitionProgress(floatValue);
                return;
        }
    }
}
