package defpackage;

import android.animation.ValueAnimator;
public final class qc8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xd8 b;

    public qc8(xd8 xd8Var, byte b) {
        this.a = b;
        this.b = xd8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xd8 xd8Var = this.b;
        switch (b) {
            case 0:
                xd8Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                xd8Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xd8Var.H1 = floatValue;
                xd8Var.F1.setTransitionProgress(floatValue);
                return;
        }
    }
}
