package defpackage;

import android.animation.ValueAnimator;
public final class so8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uo8 b;

    public so8(uo8 uo8Var, byte b) {
        this.a = b;
        this.b = uo8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uo8 uo8Var = this.b;
        switch (b) {
            case 0:
                uo8Var.getClass();
                uo8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo8Var.invalidate();
                return;
            default:
                uo8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo8Var.invalidate();
                return;
        }
    }
}
