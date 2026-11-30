package defpackage;

import android.animation.ValueAnimator;
public final class dz5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yz5 b;

    public dz5(yz5 yz5Var, byte b) {
        this.a = b;
        this.b = yz5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yz5 yz5Var = this.b;
        switch (b) {
            case 0:
                yz5Var.T1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                yz5Var.T1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
