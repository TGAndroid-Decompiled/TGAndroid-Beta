package defpackage;

import android.animation.ValueAnimator;
public final class cz7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h08 b;

    public cz7(h08 h08Var, byte b) {
        this.a = b;
        this.b = h08Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h08 h08Var = this.b;
        switch (b) {
            case 0:
                h08Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                h08Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h08Var.R1 = floatValue;
                h08Var.P1.setTransitionProgress(floatValue);
                return;
        }
    }
}
