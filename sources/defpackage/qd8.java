package defpackage;

import android.animation.ValueAnimator;
public final class qd8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ff8 b;

    public qd8(ff8 ff8Var, byte b) {
        this.a = b;
        this.b = ff8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                ff8Var.i2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ff8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ff8Var.U2 = floatValue;
                ff8Var.S2.setTransitionProgress(floatValue);
                return;
            default:
                ff8Var.x0(valueAnimator);
                return;
        }
    }
}
