package defpackage;

import android.animation.ValueAnimator;
public final class ok3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yk3 b;

    public ok3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.Y3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3Var.invalidate();
                return;
            case 1:
                yk3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3Var.invalidate();
                return;
            default:
                yk3Var.B4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3Var.invalidate();
                return;
        }
    }
}
