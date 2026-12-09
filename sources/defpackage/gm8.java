package defpackage;

import android.animation.ValueAnimator;
public final class gm8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final im8 b;

    public gm8(im8 im8Var, byte b) {
        this.a = b;
        this.b = im8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        im8 im8Var = this.b;
        switch (b) {
            case 0:
                im8Var.getClass();
                im8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im8Var.invalidate();
                return;
            default:
                im8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im8Var.invalidate();
                return;
        }
    }
}
