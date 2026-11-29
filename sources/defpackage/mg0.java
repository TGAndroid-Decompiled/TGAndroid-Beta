package defpackage;

import android.animation.ValueAnimator;
public final class mg0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pg0 b;

    public mg0(pg0 pg0Var, byte b) {
        this.a = b;
        this.b = pg0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pg0 pg0Var = this.b;
        switch (b) {
            case 0:
                pg0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pg0Var.I = true;
                pg0Var.invalidate();
                return;
            case 1:
                pg0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pg0Var.I = true;
                pg0Var.invalidate();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pg0Var.w0 = floatValue;
                pg0Var.u0.setAlpha(floatValue);
                pg0Var.invalidate();
                return;
        }
    }
}
