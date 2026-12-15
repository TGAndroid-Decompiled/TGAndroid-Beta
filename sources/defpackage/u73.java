package defpackage;

import android.animation.ValueAnimator;
public final class u73 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z73 b;

    public u73(z73 z73Var, byte b) {
        this.a = b;
        this.b = z73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z73 z73Var = this.b;
        switch (b) {
            case 0:
                z73Var.getClass();
                z73Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                z73Var.a.invalidate();
                return;
        }
    }
}
