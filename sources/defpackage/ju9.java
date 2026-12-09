package defpackage;

import android.animation.ValueAnimator;
public final class ju9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nu9 b;

    public ju9(nu9 nu9Var, byte b) {
        this.a = b;
        this.b = nu9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nu9 nu9Var = this.b;
        switch (b) {
            case 0:
                nu9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nu9Var.g();
                return;
            default:
                nu9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nu9Var.g();
                return;
        }
    }
}
