package defpackage;

import android.animation.ValueAnimator;
public final class v59 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b69 b;

    public v59(b69 b69Var, byte b) {
        this.a = b;
        this.b = b69Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b69 b69Var = this.b;
        switch (b) {
            case 0:
                b69Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b69Var.e();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b69Var.U = floatValue;
                b69Var.r.setUseGyroscope(floatValue);
                return;
        }
    }
}
