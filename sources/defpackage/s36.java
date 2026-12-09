package defpackage;

import android.animation.ValueAnimator;
public final class s36 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o46 b;

    public s36(o46 o46Var, byte b) {
        this.a = b;
        this.b = o46Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o46 o46Var = this.b;
        switch (b) {
            case 0:
                o46Var.J1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                o46Var.J1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
