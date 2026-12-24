package defpackage;

import android.animation.ValueAnimator;
public final class db6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zb6 b;

    public db6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zb6 zb6Var = this.b;
        switch (b) {
            case 0:
                zb6Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                zb6Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
