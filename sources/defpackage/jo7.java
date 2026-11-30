package defpackage;

import android.animation.ValueAnimator;
public final class jo7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ep7 b;

    public jo7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ep7Var.e1();
                return;
            default:
                ep7Var.G0();
                return;
        }
    }
}
