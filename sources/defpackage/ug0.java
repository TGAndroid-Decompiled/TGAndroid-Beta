package defpackage;

import android.animation.ValueAnimator;
public final class ug0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xg0 b;

    public ug0(xg0 xg0Var, byte b) {
        this.a = b;
        this.b = xg0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xg0 xg0Var = this.b;
        switch (b) {
            case 0:
                xg0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg0Var.I = true;
                xg0Var.invalidate();
                return;
            case 1:
                xg0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg0Var.I = true;
                xg0Var.invalidate();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg0Var.w0 = floatValue;
                xg0Var.u0.setAlpha(floatValue);
                xg0Var.invalidate();
                return;
        }
    }
}
