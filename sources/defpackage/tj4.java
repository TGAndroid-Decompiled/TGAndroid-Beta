package defpackage;

import android.animation.ValueAnimator;
public final class tj4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ak4 b;

    public tj4(ak4 ak4Var, byte b) {
        this.a = b;
        this.b = ak4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ak4 ak4Var = this.b;
        switch (b) {
            case 0:
                ak4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ak4Var.invalidate();
                return;
            default:
                ak4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ak4Var.invalidate();
                return;
        }
    }
}
