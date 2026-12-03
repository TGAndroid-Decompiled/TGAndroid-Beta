package defpackage;

import android.animation.ValueAnimator;
public final class qi4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xi4 b;

    public qi4(xi4 xi4Var, byte b) {
        this.a = b;
        this.b = xi4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xi4 xi4Var = this.b;
        switch (b) {
            case 0:
                xi4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi4Var.invalidate();
                return;
            default:
                xi4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi4Var.invalidate();
                return;
        }
    }
}
