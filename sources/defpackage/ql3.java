package defpackage;

import android.animation.ValueAnimator;
public final class ql3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final am3 b;

    public ql3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.Y3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3Var.invalidate();
                return;
            case 1:
                am3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3Var.invalidate();
                return;
            default:
                am3Var.B4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3Var.invalidate();
                return;
        }
    }
}
