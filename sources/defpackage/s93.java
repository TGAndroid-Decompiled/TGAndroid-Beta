package defpackage;

import android.animation.ValueAnimator;
public final class s93 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x93 b;

    public s93(x93 x93Var, byte b) {
        this.a = b;
        this.b = x93Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x93 x93Var = this.b;
        switch (b) {
            case 0:
                x93Var.getClass();
                x93Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                x93Var.a.invalidate();
                return;
        }
    }
}
