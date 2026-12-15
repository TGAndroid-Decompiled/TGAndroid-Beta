package defpackage;

import android.animation.ValueAnimator;
public final class an8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cn8 b;

    public an8(cn8 cn8Var, byte b) {
        this.a = b;
        this.b = cn8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cn8 cn8Var = this.b;
        switch (b) {
            case 0:
                cn8Var.getClass();
                cn8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cn8Var.invalidate();
                return;
            default:
                cn8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cn8Var.invalidate();
                return;
        }
    }
}
