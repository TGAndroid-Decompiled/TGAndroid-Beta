package defpackage;

import android.animation.ValueAnimator;
public final class l72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p72 b;

    public l72(p72 p72Var, byte b) {
        this.a = b;
        this.b = p72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p72 p72Var = this.b;
        switch (b) {
            case 0:
                p72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p72Var.invalidate();
                return;
            default:
                p72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p72Var.invalidate();
                return;
        }
    }
}
