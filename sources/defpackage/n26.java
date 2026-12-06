package defpackage;

import android.animation.ValueAnimator;
public final class n26 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i36 b;

    public n26(i36 i36Var, byte b) {
        this.a = b;
        this.b = i36Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i36 i36Var = this.b;
        switch (b) {
            case 0:
                i36Var.J1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                i36Var.J1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
