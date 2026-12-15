package defpackage;

import android.animation.ValueAnimator;
public final class n48 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s58 b;

    public n48(s58 s58Var, byte b) {
        this.a = b;
        this.b = s58Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                s58Var.U1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                s58Var.U1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s58Var.C1 = floatValue;
                s58Var.A1.setTransitionProgress(floatValue);
                return;
        }
    }
}
