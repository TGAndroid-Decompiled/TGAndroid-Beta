package defpackage;

import android.animation.ValueAnimator;
public final class i53 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n53 b;

    public i53(n53 n53Var, byte b) {
        this.a = b;
        this.b = n53Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n53 n53Var = this.b;
        switch (b) {
            case 0:
                n53Var.getClass();
                n53Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                n53Var.a.invalidate();
                return;
        }
    }
}
