package defpackage;

import android.animation.ValueAnimator;
public final class uk8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jm8 b;

    public uk8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                jm8Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jm8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jm8Var.X2 = floatValue;
                jm8Var.V2.setTransitionProgress(floatValue);
                return;
            default:
                jm8Var.x0(valueAnimator);
                return;
        }
    }
}
