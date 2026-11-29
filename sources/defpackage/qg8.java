package defpackage;

import android.animation.ValueAnimator;
public final class qg8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sg8 b;

    public qg8(sg8 sg8Var, byte b) {
        this.a = b;
        this.b = sg8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sg8 sg8Var = this.b;
        switch (b) {
            case 0:
                sg8Var.getClass();
                sg8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sg8Var.invalidate();
                return;
            default:
                sg8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sg8Var.invalidate();
                return;
        }
    }
}
