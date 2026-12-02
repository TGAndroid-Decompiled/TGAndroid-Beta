package defpackage;

import android.animation.ValueAnimator;
public final class sw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ux0 b;

    public sw0(ux0 ux0Var, byte b) {
        this.a = b;
        this.b = ux0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                ux0Var.S0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ux0Var.i();
                return;
            default:
                ux0Var.F.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
