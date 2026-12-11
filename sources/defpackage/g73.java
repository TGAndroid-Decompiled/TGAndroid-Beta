package defpackage;

import android.animation.ValueAnimator;
public final class g73 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l73 b;

    public g73(l73 l73Var, byte b) {
        this.a = b;
        this.b = l73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l73 l73Var = this.b;
        switch (b) {
            case 0:
                l73Var.getClass();
                l73Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                l73Var.a.invalidate();
                return;
        }
    }
}
