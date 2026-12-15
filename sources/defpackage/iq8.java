package defpackage;

import android.animation.ValueAnimator;
public final class iq8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rq8 b;

    public iq8(rq8 rq8Var, byte b) {
        this.a = b;
        this.b = rq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rq8 rq8Var = this.b;
        switch (b) {
            case 0:
                rq8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                rq8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
