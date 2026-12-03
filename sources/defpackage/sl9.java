package defpackage;

import android.animation.ValueAnimator;
public final class sl9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hm9 b;

    public sl9(hm9 hm9Var, byte b) {
        this.a = b;
        this.b = hm9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                hm9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hm9Var.A0();
                hm9Var.Q.setTranslationX(pl.W1(hm9Var.J, hm9Var.H[0] - hm9Var.I[0], 0));
                hm9Var.Q.setTranslationY(pl.W1(hm9Var.J, hm9Var.H[1] - hm9Var.I[1], 0));
                hm9Var.P.invalidate();
                return;
            default:
                hm9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hm9Var.c0();
                return;
        }
    }
}
