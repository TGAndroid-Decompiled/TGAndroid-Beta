package defpackage;

import android.animation.ValueAnimator;
public final class v01 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c11 b;

    public v01(c11 c11Var, byte b) {
        this.a = b;
        this.b = c11Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c11 c11Var = this.b;
        switch (b) {
            case 0:
                c11Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c11Var.invalidate();
                return;
            case 1:
                c11Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                c11Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c11Var.invalidate();
                return;
        }
    }
}
