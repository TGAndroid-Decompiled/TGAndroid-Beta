package defpackage;

import android.animation.ValueAnimator;
public final class eu8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gu8 b;

    public eu8(gu8 gu8Var, byte b) {
        this.a = b;
        this.b = gu8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gu8 gu8Var = this.b;
        switch (b) {
            case 0:
                gu8Var.getClass();
                gu8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gu8Var.invalidate();
                return;
            default:
                gu8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gu8Var.invalidate();
                return;
        }
    }
}
