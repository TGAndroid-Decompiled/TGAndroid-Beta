package defpackage;

import android.animation.ValueAnimator;
public final class p69 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u69 b;

    public p69(u69 u69Var, byte b) {
        this.a = b;
        this.b = u69Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u69 u69Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u69Var.R = floatValue;
                u69Var.r.setUseGyroscope(floatValue);
                return;
            default:
                u69Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u69Var.e();
                return;
        }
    }
}
