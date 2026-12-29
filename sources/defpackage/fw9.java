package defpackage;

import android.animation.ValueAnimator;
public final class fw9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final iw9 b;

    public fw9(iw9 iw9Var, byte b) {
        this.a = b;
        this.b = iw9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iw9 iw9Var = this.b;
        switch (b) {
            case 0:
                iw9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iw9Var.g();
                return;
            default:
                iw9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iw9Var.g();
                return;
        }
    }
}
