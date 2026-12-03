package defpackage;

import android.animation.ValueAnimator;
public final class ri4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yi4 b;

    public ri4(yi4 yi4Var, byte b) {
        this.a = b;
        this.b = yi4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yi4 yi4Var = this.b;
        switch (b) {
            case 0:
                yi4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi4Var.invalidate();
                return;
            default:
                yi4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi4Var.invalidate();
                return;
        }
    }
}
