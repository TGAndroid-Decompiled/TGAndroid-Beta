package defpackage;

import android.animation.ValueAnimator;
public final class eq9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hq9 b;

    public eq9(hq9 hq9Var, byte b) {
        this.a = b;
        this.b = hq9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hq9 hq9Var = this.b;
        switch (b) {
            case 0:
                hq9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hq9Var.g();
                return;
            default:
                hq9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hq9Var.g();
                return;
        }
    }
}
