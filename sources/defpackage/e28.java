package defpackage;

import android.animation.ValueAnimator;
public final class e28 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j38 b;

    public e28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.n2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                j38Var.n2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j38Var.V1 = floatValue;
                j38Var.T1.setTransitionProgress(floatValue);
                return;
        }
    }
}
