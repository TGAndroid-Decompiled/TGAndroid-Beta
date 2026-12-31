package defpackage;

import android.animation.ValueAnimator;
public final class qu1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vk7 b;

    public qu1(vk7 vk7Var, byte b) {
        this.a = b;
        this.b = vk7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vk7 vk7Var = this.b;
        switch (b) {
            case 0:
                vk7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                vk7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                vk7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
