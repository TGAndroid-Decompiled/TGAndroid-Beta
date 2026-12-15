package defpackage;

import android.animation.ValueAnimator;
public final class hq8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qq8 b;

    public hq8(qq8 qq8Var, byte b) {
        this.a = b;
        this.b = qq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qq8 qq8Var = this.b;
        switch (b) {
            case 0:
                qq8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                qq8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
