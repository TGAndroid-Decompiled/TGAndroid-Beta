package defpackage;

import android.animation.ValueAnimator;
public final class io9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xo9 b;

    public io9(xo9 xo9Var, byte b) {
        this.a = b;
        this.b = xo9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xo9 xo9Var = this.b;
        switch (b) {
            case 0:
                xo9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xo9Var.I0();
                xo9Var.T.setTranslationX(nm.Y1(xo9Var.M, xo9Var.K[0] - xo9Var.L[0], 0));
                xo9Var.T.setTranslationY(nm.Y1(xo9Var.M, xo9Var.K[1] - xo9Var.L[1], 0));
                xo9Var.S.invalidate();
                return;
            default:
                xo9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xo9Var.k0();
                return;
        }
    }
}
