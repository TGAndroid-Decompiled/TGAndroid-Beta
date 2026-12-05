package defpackage;

import android.animation.ValueAnimator;
public final class ao8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jo8 b;

    public ao8(jo8 jo8Var, byte b) {
        this.a = b;
        this.b = jo8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jo8 jo8Var = this.b;
        switch (b) {
            case 0:
                jo8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                jo8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
