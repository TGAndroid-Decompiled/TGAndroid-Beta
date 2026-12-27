package defpackage;

import android.animation.ValueAnimator;
public final class av8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cv8 b;

    public av8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cv8 cv8Var = this.b;
        switch (b) {
            case 0:
                cv8Var.getClass();
                cv8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.invalidate();
                return;
            default:
                cv8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.invalidate();
                return;
        }
    }
}
