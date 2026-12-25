package defpackage;

import android.animation.ValueAnimator;
public final class uw9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kx9 b;

    public uw9(kx9 kx9Var, byte b) {
        this.a = b;
        this.b = kx9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kx9 kx9Var = this.b;
        switch (b) {
            case 0:
                kx9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kx9Var.I0();
                kx9Var.T.setTranslationX(cn.Y1(kx9Var.M, kx9Var.K[0] - kx9Var.L[0], 0));
                kx9Var.T.setTranslationY(cn.Y1(kx9Var.M, kx9Var.K[1] - kx9Var.L[1], 0));
                kx9Var.S.invalidate();
                return;
            default:
                kx9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kx9Var.j0();
                return;
        }
    }
}
