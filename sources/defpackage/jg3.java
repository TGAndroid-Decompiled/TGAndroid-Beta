package defpackage;

import android.animation.ValueAnimator;
public final class jg3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tg3 b;

    public jg3(tg3 tg3Var, byte b) {
        this.a = b;
        this.b = tg3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tg3 tg3Var = this.b;
        switch (b) {
            case 0:
                tg3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3Var.invalidate();
                return;
            case 1:
                tg3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3Var.invalidate();
                return;
            default:
                tg3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3Var.invalidate();
                return;
        }
    }
}
