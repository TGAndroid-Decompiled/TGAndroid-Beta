package defpackage;

import android.animation.ValueAnimator;
public final class lv9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ov9 b;

    public lv9(ov9 ov9Var, byte b) {
        this.a = b;
        this.b = ov9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ov9 ov9Var = this.b;
        switch (b) {
            case 0:
                ov9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov9Var.g();
                return;
            default:
                ov9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov9Var.g();
                return;
        }
    }
}
