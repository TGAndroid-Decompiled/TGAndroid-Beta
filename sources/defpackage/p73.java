package defpackage;

import android.animation.ValueAnimator;
public final class p73 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u73 b;

    public p73(u73 u73Var, byte b) {
        this.a = b;
        this.b = u73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u73 u73Var = this.b;
        switch (b) {
            case 0:
                u73Var.getClass();
                u73Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                u73Var.a.invalidate();
                return;
        }
    }
}
