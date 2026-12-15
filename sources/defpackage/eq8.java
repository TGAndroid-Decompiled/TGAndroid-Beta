package defpackage;

import android.animation.ValueAnimator;
public final class eq8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nq8 b;

    public eq8(nq8 nq8Var, byte b) {
        this.a = b;
        this.b = nq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nq8 nq8Var = this.b;
        switch (b) {
            case 0:
                nq8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                nq8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
