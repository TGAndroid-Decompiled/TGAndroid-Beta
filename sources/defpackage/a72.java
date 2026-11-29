package defpackage;

import android.animation.ValueAnimator;
public final class a72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e72 b;

    public a72(e72 e72Var, byte b) {
        this.a = b;
        this.b = e72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e72 e72Var = this.b;
        switch (b) {
            case 0:
                e72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e72Var.invalidate();
                return;
            default:
                e72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e72Var.invalidate();
                return;
        }
    }
}
