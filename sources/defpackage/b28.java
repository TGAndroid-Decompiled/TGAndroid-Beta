package defpackage;

import android.animation.ValueAnimator;
public final class b28 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g38 b;

    public b28(g38 g38Var, byte b) {
        this.a = b;
        this.b = g38Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                g38Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                g38Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g38Var.H1 = floatValue;
                g38Var.F1.setTransitionProgress(floatValue);
                return;
        }
    }
}
