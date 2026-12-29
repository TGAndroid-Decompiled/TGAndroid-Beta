package defpackage;

import android.animation.ValueAnimator;
public final class ds4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fs4 b;

    public ds4(fs4 fs4Var, byte b) {
        this.a = b;
        this.b = fs4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fs4 fs4Var = this.b;
        switch (b) {
            case 0:
                fs4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fs4Var.invalidate();
                return;
            case 1:
                fs4Var.getClass();
                fs4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fs4Var.invalidate();
                return;
            default:
                fs4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fs4Var.invalidate();
                return;
        }
    }
}
