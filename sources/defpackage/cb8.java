package defpackage;

import android.animation.ValueAnimator;
public final class cb8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ic8 b;

    public cb8(ic8 ic8Var, byte b) {
        this.a = b;
        this.b = ic8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ic8 ic8Var = this.b;
        switch (b) {
            case 0:
                ic8Var.X1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ic8Var.X1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ic8Var.F1 = floatValue;
                ic8Var.D1.setTransitionProgress(floatValue);
                return;
        }
    }
}
