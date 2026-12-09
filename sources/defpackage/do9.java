package defpackage;

import android.animation.ValueAnimator;
public final class do9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final so9 b;

    public do9(so9 so9Var, byte b) {
        this.a = b;
        this.b = so9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        so9 so9Var = this.b;
        switch (b) {
            case 0:
                so9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                so9Var.A0();
                so9Var.Q.setTranslationX(bm.X1(so9Var.J, so9Var.H[0] - so9Var.I[0], 0));
                so9Var.Q.setTranslationY(bm.X1(so9Var.J, so9Var.H[1] - so9Var.I[1], 0));
                so9Var.P.invalidate();
                return;
            default:
                so9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                so9Var.c0();
                return;
        }
    }
}
