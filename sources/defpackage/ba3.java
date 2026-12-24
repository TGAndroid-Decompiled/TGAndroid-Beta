package defpackage;

import android.animation.ValueAnimator;
public final class ba3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ga3 b;

    public ba3(ga3 ga3Var, byte b) {
        this.a = b;
        this.b = ga3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ga3 ga3Var = this.b;
        switch (b) {
            case 0:
                ga3Var.getClass();
                ga3Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ga3Var.a.invalidate();
                return;
        }
    }
}
