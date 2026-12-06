package defpackage;

import android.animation.ValueAnimator;
public final class ho8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qo8 b;

    public ho8(qo8 qo8Var, byte b) {
        this.a = b;
        this.b = qo8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qo8 qo8Var = this.b;
        switch (b) {
            case 0:
                qo8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                qo8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
