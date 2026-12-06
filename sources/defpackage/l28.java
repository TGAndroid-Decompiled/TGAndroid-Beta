package defpackage;

import android.animation.ValueAnimator;
public final class l28 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q38 b;

    public l28(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.T1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                q38Var.T1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q38Var.B1 = floatValue;
                q38Var.z1.setTransitionProgress(floatValue);
                return;
        }
    }
}
