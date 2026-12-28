package defpackage;

import android.animation.ValueAnimator;
public final class s48 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y58 b;

    public s48(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                y58Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y58Var.H1 = floatValue;
                y58Var.F1.setTransitionProgress(floatValue);
                return;
        }
    }
}
