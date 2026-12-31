package defpackage;

import android.animation.ValueAnimator;
public final class o16 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j26 b;

    public o16(j26 j26Var, byte b) {
        this.a = b;
        this.b = j26Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j26 j26Var = this.b;
        switch (b) {
            case 0:
                j26Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                j26Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
