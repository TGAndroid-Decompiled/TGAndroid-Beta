package defpackage;

import android.animation.ValueAnimator;
public final class p72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final t72 b;

    public p72(t72 t72Var, byte b) {
        this.a = b;
        this.b = t72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t72 t72Var = this.b;
        switch (b) {
            case 0:
                t72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t72Var.invalidate();
                return;
            default:
                t72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t72Var.invalidate();
                return;
        }
    }
}
