package defpackage;

import android.animation.ValueAnimator;
public final class ll3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vl3 b;

    public ll3(vl3 vl3Var, byte b) {
        this.a = b;
        this.b = vl3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vl3 vl3Var = this.b;
        switch (b) {
            case 0:
                vl3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3Var.invalidate();
                return;
            case 1:
                vl3Var.a4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3Var.invalidate();
                return;
            default:
                vl3Var.C4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3Var.invalidate();
                return;
        }
    }
}
