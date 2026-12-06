package defpackage;

import android.animation.ValueAnimator;
public final class jn9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yn9 b;

    public jn9(yn9 yn9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn9Var.A0();
                yn9Var.Q.setTranslationX(ul.W1(yn9Var.J, yn9Var.H[0] - yn9Var.I[0], 0));
                yn9Var.Q.setTranslationY(ul.W1(yn9Var.J, yn9Var.H[1] - yn9Var.I[1], 0));
                yn9Var.P.invalidate();
                return;
            default:
                yn9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn9Var.c0();
                return;
        }
    }
}
