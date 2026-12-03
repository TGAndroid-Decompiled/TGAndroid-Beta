package defpackage;

import android.animation.ValueAnimator;
public final class rl9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gm9 b;

    public rl9(gm9 gm9Var, byte b) {
        this.a = b;
        this.b = gm9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                gm9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm9Var.A0();
                gm9Var.Q.setTranslationX(ol.V1(gm9Var.J, gm9Var.H[0] - gm9Var.I[0], 0));
                gm9Var.Q.setTranslationY(ol.V1(gm9Var.J, gm9Var.H[1] - gm9Var.I[1], 0));
                gm9Var.P.invalidate();
                return;
            default:
                gm9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm9Var.c0();
                return;
        }
    }
}
