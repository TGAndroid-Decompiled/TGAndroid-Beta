package defpackage;

import android.animation.ValueAnimator;
public final class ql8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fn8 b;

    public ql8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                fn8Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fn8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fn8Var.X2 = floatValue;
                fn8Var.V2.setTransitionProgress(floatValue);
                return;
            default:
                fn8Var.x0(valueAnimator);
                return;
        }
    }
}
