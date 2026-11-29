package defpackage;

import android.animation.ValueAnimator;
public final class g63 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l63 b;

    public g63(l63 l63Var, byte b) {
        this.a = b;
        this.b = l63Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                l63Var.getClass();
                l63Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                l63Var.a.invalidate();
                return;
        }
    }
}
