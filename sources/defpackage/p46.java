package defpackage;

import android.animation.ValueAnimator;
public final class p46 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k56 b;

    public p46(k56 k56Var, byte b) {
        this.a = b;
        this.b = k56Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k56 k56Var = this.b;
        switch (b) {
            case 0:
                k56Var.K1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                k56Var.K1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
