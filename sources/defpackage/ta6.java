package defpackage;

import android.animation.ValueAnimator;
public final class ta6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wa6 b;
    public final va6 c;

    public ta6(wa6 wa6Var, va6 va6Var, byte b) {
        this.a = b;
        this.b = wa6Var;
        this.c = va6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        va6 va6Var = this.c;
        wa6 wa6Var = this.b;
        switch (b) {
            case 0:
                va6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wa6Var.invalidate();
                return;
            default:
                wa6Var.getClass();
                va6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wa6Var.invalidate();
                return;
        }
    }
}
