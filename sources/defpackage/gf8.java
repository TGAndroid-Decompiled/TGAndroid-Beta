package defpackage;

import android.animation.ValueAnimator;
public final class gf8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vg8 b;

    public gf8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                vg8Var.i2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg8Var.U2 = floatValue;
                vg8Var.S2.setTransitionProgress(floatValue);
                return;
            default:
                vg8Var.x0(valueAnimator);
                return;
        }
    }
}
