package defpackage;

import android.animation.ValueAnimator;
public final class ho4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jo4 b;

    public ho4(jo4 jo4Var, byte b) {
        this.a = b;
        this.b = jo4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jo4 jo4Var = this.b;
        switch (b) {
            case 0:
                jo4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jo4Var.invalidate();
                return;
            case 1:
                jo4Var.getClass();
                jo4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jo4Var.invalidate();
                return;
            default:
                jo4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jo4Var.invalidate();
                return;
        }
    }
}
