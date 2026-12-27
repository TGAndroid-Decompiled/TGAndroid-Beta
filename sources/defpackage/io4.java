package defpackage;

import android.animation.ValueAnimator;
public final class io4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qo4 b;

    public io4(qo4 qo4Var, byte b) {
        this.a = b;
        this.b = qo4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qo4 qo4Var = this.b;
        switch (b) {
            case 0:
                qo4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qo4Var.invalidate();
                return;
            default:
                qo4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qo4Var.invalidate();
                return;
        }
    }
}
