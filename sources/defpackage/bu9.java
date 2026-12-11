package defpackage;

import android.animation.ValueAnimator;
public final class bu9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eu9 b;

    public bu9(eu9 eu9Var, byte b) {
        this.a = b;
        this.b = eu9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eu9 eu9Var = this.b;
        switch (b) {
            case 0:
                eu9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eu9Var.g();
                return;
            default:
                eu9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eu9Var.g();
                return;
        }
    }
}
