package defpackage;

import android.animation.ValueAnimator;
public final class dm8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mm8 b;

    public dm8(mm8 mm8Var, byte b) {
        this.a = b;
        this.b = mm8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mm8 mm8Var = this.b;
        switch (b) {
            case 0:
                mm8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                mm8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
