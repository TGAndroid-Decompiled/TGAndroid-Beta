package defpackage;

import android.animation.ValueAnimator;
public final class gy7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mz7 b;

    public gy7(mz7 mz7Var, byte b) {
        this.a = b;
        this.b = mz7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                mz7Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                mz7Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz7Var.R1 = floatValue;
                mz7Var.P1.setTransitionProgress(floatValue);
                return;
        }
    }
}
