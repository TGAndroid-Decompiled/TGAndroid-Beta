package defpackage;

import android.animation.ValueAnimator;
public final class ej3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bm3 b;

    public ej3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.T4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                bm3Var.Z4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                bm3Var.X4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
