package defpackage;

import android.animation.ValueAnimator;
public final class gw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ix0 b;

    public gw0(ix0 ix0Var, byte b) {
        this.a = b;
        this.b = ix0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                ix0Var.S0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ix0Var.i();
                return;
            default:
                ix0Var.F.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
