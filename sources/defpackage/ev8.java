package defpackage;

import android.animation.ValueAnimator;
public final class ev8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gv8 b;

    public ev8(gv8 gv8Var, byte b) {
        this.a = b;
        this.b = gv8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gv8 gv8Var = this.b;
        switch (b) {
            case 0:
                gv8Var.getClass();
                gv8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gv8Var.invalidate();
                return;
            default:
                gv8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gv8Var.invalidate();
                return;
        }
    }
}
