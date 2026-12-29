package defpackage;

import android.animation.ValueAnimator;
public final class l68 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q78 b;

    public l68(q78 q78Var, byte b) {
        this.a = b;
        this.b = q78Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                q78Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                q78Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q78Var.H1 = floatValue;
                q78Var.F1.setTransitionProgress(floatValue);
                return;
        }
    }
}
