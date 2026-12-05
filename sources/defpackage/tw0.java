package defpackage;

import android.animation.ValueAnimator;
public final class tw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vx0 b;

    public tw0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                vx0Var.S0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vx0Var.h();
                return;
            default:
                vx0Var.F.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
