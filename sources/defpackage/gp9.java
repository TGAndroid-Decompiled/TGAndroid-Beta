package defpackage;

import android.animation.ValueAnimator;
public final class gp9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wp9 b;

    public gp9(wp9 wp9Var, byte b) {
        this.a = b;
        this.b = wp9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                wp9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wp9Var.B0();
                wp9Var.Q.setTranslationX(bm.X1(wp9Var.J, wp9Var.H[0] - wp9Var.I[0], 0));
                wp9Var.Q.setTranslationY(bm.X1(wp9Var.J, wp9Var.H[1] - wp9Var.I[1], 0));
                wp9Var.P.invalidate();
                return;
            default:
                wp9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wp9Var.d0();
                return;
        }
    }
}
