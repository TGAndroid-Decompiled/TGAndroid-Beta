package defpackage;

import android.animation.ValueAnimator;
public final class r46 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m56 b;

    public r46(m56 m56Var, byte b) {
        this.a = b;
        this.b = m56Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m56 m56Var = this.b;
        switch (b) {
            case 0:
                m56Var.K1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                m56Var.K1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
