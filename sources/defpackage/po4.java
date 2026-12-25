package defpackage;

import android.animation.ValueAnimator;
public final class po4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xo4 b;

    public po4(xo4 xo4Var, byte b) {
        this.a = b;
        this.b = xo4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xo4 xo4Var = this.b;
        switch (b) {
            case 0:
                xo4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xo4Var.invalidate();
                return;
            default:
                xo4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xo4Var.invalidate();
                return;
        }
    }
}
