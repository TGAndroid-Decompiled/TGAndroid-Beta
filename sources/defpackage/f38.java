package defpackage;

import android.animation.ValueAnimator;
public final class f38 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m48 b;

    public f38(m48 m48Var, byte b) {
        this.a = b;
        this.b = m48Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m48 m48Var = this.b;
        switch (b) {
            case 0:
                m48Var.T1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                m48Var.T1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m48Var.B1 = floatValue;
                m48Var.z1.setTransitionProgress(floatValue);
                return;
        }
    }
}
