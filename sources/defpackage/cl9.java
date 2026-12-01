package defpackage;

import android.animation.ValueAnimator;
public final class cl9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rl9 b;

    public cl9(rl9 rl9Var, byte b) {
        this.a = b;
        this.b = rl9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rl9 rl9Var = this.b;
        switch (b) {
            case 0:
                rl9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl9Var.A0();
                rl9Var.Q.setTranslationX(gl.V1(rl9Var.J, rl9Var.H[0] - rl9Var.I[0], 0));
                rl9Var.Q.setTranslationY(gl.V1(rl9Var.J, rl9Var.H[1] - rl9Var.I[1], 0));
                rl9Var.P.invalidate();
                return;
            default:
                rl9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl9Var.c0();
                return;
        }
    }
}
