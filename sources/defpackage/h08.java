package defpackage;

import android.animation.ValueAnimator;
public final class h08 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m18 b;

    public h08(m18 m18Var, byte b) {
        this.a = b;
        this.b = m18Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                m18Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m18Var.R1 = floatValue;
                m18Var.P1.setTransitionProgress(floatValue);
                return;
        }
    }
}
