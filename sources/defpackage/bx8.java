package defpackage;

import android.animation.ValueAnimator;
public final class bx8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kx8 b;

    public bx8(kx8 kx8Var, byte b) {
        this.a = b;
        this.b = kx8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kx8 kx8Var = this.b;
        switch (b) {
            case 0:
                kx8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                kx8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
