package defpackage;

import android.animation.ValueAnimator;
public final class k4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o4 b;

    public k4(o4 o4Var, byte b) {
        this.a = b;
        this.b = o4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o4 o4Var = this.b;
        switch (b) {
            case 0:
                o4Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4Var.invalidate();
                o4Var.S = null;
                return;
            case 1:
                o4Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4Var.invalidate();
                o4Var.T = null;
                return;
            default:
                o4Var.d0.b(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
        }
    }
}
