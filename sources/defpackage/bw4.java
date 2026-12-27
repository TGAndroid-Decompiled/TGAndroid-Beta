package defpackage;

import android.animation.ValueAnimator;
public final class bw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dw4 b;

    public bw4(dw4 dw4Var, byte b) {
        this.a = b;
        this.b = dw4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dw4 dw4Var = this.b;
        switch (b) {
            case 0:
                dw4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dw4Var.invalidate();
                return;
            case 1:
                dw4Var.getClass();
                dw4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                dw4Var.invalidate();
                return;
            default:
                dw4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dw4Var.invalidate();
                return;
        }
    }
}
