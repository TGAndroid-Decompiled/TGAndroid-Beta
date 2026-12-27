package defpackage;

import android.animation.ValueAnimator;
public final class nx9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ey9 b;

    public nx9(ey9 ey9Var, byte b) {
        this.a = b;
        this.b = ey9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ey9 ey9Var = this.b;
        switch (b) {
            case 0:
                ey9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ey9Var.I0();
                ey9Var.T.setTranslationX(an.Y1(ey9Var.M, ey9Var.K[0] - ey9Var.L[0], 0));
                ey9Var.T.setTranslationY(an.Y1(ey9Var.M, ey9Var.K[1] - ey9Var.L[1], 0));
                ey9Var.S.invalidate();
                return;
            default:
                ey9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ey9Var.k0();
                return;
        }
    }
}
