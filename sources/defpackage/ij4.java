package defpackage;

import android.animation.ValueAnimator;
public final class ij4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pj4 b;

    public ij4(pj4 pj4Var, byte b) {
        this.a = b;
        this.b = pj4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pj4 pj4Var = this.b;
        switch (b) {
            case 0:
                pj4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pj4Var.invalidate();
                return;
            default:
                pj4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pj4Var.invalidate();
                return;
        }
    }
}
