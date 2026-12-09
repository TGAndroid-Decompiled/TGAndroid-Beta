package defpackage;

import android.animation.ValueAnimator;
public final class i96 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l96 b;
    public final k96 c;

    public i96(l96 l96Var, k96 k96Var, byte b) {
        this.a = b;
        this.b = l96Var;
        this.c = k96Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k96 k96Var = this.c;
        l96 l96Var = this.b;
        switch (b) {
            case 0:
                k96Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l96Var.invalidate();
                return;
            default:
                l96Var.getClass();
                k96Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l96Var.invalidate();
                return;
        }
    }
}
