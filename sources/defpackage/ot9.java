package defpackage;

import android.animation.ValueAnimator;
public final class ot9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rt9 b;

    public ot9(rt9 rt9Var, byte b) {
        this.a = b;
        this.b = rt9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rt9 rt9Var = this.b;
        switch (b) {
            case 0:
                rt9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rt9Var.g();
                return;
            default:
                rt9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rt9Var.g();
                return;
        }
    }
}
