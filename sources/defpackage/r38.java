package defpackage;

import android.animation.ValueAnimator;
public final class r38 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y48 b;

    public r38(y48 y48Var, byte b) {
        this.a = b;
        this.b = y48Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y48 y48Var = this.b;
        switch (b) {
            case 0:
                y48Var.T1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                y48Var.T1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y48Var.B1 = floatValue;
                y48Var.z1.setTransitionProgress(floatValue);
                return;
        }
    }
}
