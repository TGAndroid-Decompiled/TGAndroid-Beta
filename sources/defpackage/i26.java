package defpackage;

import android.animation.ValueAnimator;
public final class i26 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d36 b;

    public i26(d36 d36Var, byte b) {
        this.a = b;
        this.b = d36Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d36 d36Var = this.b;
        switch (b) {
            case 0:
                d36Var.d2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                d36Var.d2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
