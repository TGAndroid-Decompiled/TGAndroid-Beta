package defpackage;

import android.animation.ValueAnimator;
public final class el8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hl8 b;

    public el8(hl8 hl8Var, byte b) {
        this.a = b;
        this.b = hl8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hl8 hl8Var = this.b;
        switch (b) {
            case 0:
                hl8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hl8Var.c(true);
                return;
            default:
                hl8Var.getClass();
                hl8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hl8Var.c(true);
                return;
        }
    }
}
