package defpackage;

import android.animation.ValueAnimator;
public final class d16 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y16 b;

    public d16(y16 y16Var, byte b) {
        this.a = b;
        this.b = y16Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y16 y16Var = this.b;
        switch (b) {
            case 0:
                y16Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                y16Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
