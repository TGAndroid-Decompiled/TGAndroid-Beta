package defpackage;

import android.animation.ValueAnimator;
public final class sl3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cm3 b;

    public sl3(cm3 cm3Var, byte b) {
        this.a = b;
        this.b = cm3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cm3 cm3Var = this.b;
        switch (b) {
            case 0:
                cm3Var.Y3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3Var.invalidate();
                return;
            case 1:
                cm3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3Var.invalidate();
                return;
            default:
                cm3Var.B4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3Var.invalidate();
                return;
        }
    }
}
