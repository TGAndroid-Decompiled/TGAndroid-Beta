package defpackage;

import android.animation.ValueAnimator;
public final class pg0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sg0 b;

    public pg0(sg0 sg0Var, byte b) {
        this.a = b;
        this.b = sg0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sg0 sg0Var = this.b;
        switch (b) {
            case 0:
                sg0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sg0Var.I = true;
                sg0Var.invalidate();
                return;
            case 1:
                sg0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sg0Var.I = true;
                sg0Var.invalidate();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sg0Var.w0 = floatValue;
                sg0Var.u0.setAlpha(floatValue);
                sg0Var.invalidate();
                return;
        }
    }
}
