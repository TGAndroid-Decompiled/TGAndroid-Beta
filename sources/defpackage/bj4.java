package defpackage;

import android.animation.ValueAnimator;
public final class bj4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ij4 b;

    public bj4(ij4 ij4Var, byte b) {
        this.a = b;
        this.b = ij4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ij4 ij4Var = this.b;
        switch (b) {
            case 0:
                ij4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij4Var.invalidate();
                return;
            default:
                ij4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij4Var.invalidate();
                return;
        }
    }
}
