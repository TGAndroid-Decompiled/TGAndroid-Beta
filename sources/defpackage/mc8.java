package defpackage;

import android.animation.ValueAnimator;
public final class mc8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sd8 b;

    public mc8(sd8 sd8Var, byte b) {
        this.a = b;
        this.b = sd8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                sd8Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                sd8Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd8Var.H1 = floatValue;
                sd8Var.F1.setTransitionProgress(floatValue);
                return;
        }
    }
}
