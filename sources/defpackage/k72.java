package defpackage;

import android.animation.ValueAnimator;
public final class k72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o72 b;

    public k72(o72 o72Var, byte b) {
        this.a = b;
        this.b = o72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o72 o72Var = this.b;
        switch (b) {
            case 0:
                o72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o72Var.invalidate();
                return;
            default:
                o72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o72Var.invalidate();
                return;
        }
    }
}
