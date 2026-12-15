package defpackage;

import android.animation.ValueAnimator;
public final class i48 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o58 b;

    public i48(o58 o58Var, byte b) {
        this.a = b;
        this.b = o58Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                o58Var.U1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                o58Var.U1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o58Var.C1 = floatValue;
                o58Var.A1.setTransitionProgress(floatValue);
                return;
        }
    }
}
