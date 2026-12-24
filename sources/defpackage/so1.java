package defpackage;

import android.animation.ValueAnimator;
public final class so1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yx1 b;

    public so1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.hd();
                return;
            case 1:
                yx1Var.mb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.T7();
                return;
            case 2:
                yx1Var.mb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.T7();
                return;
            case 3:
                yx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.hd();
                return;
            default:
                yx1Var.i9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lw1 lw1Var = yx1Var.q1;
                if (lw1Var != null) {
                    lw1Var.invalidate();
                    yx1Var.E0.invalidate();
                    return;
                }
                return;
        }
    }
}
