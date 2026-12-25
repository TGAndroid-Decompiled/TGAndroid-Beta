package defpackage;

import android.animation.ValueAnimator;
public final class rb8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xc8 b;

    public rb8(xc8 xc8Var, byte b) {
        this.a = b;
        this.b = xc8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                xc8Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                xc8Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc8Var.H1 = floatValue;
                xc8Var.F1.setTransitionProgress(floatValue);
                return;
        }
    }
}
