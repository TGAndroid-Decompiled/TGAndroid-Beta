package defpackage;

import android.animation.ValueAnimator;
public final class e16 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z16 b;

    public e16(z16 z16Var, byte b) {
        this.a = b;
        this.b = z16Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z16 z16Var = this.b;
        switch (b) {
            case 0:
                z16Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                z16Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
