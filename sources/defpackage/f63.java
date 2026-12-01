package defpackage;

import android.animation.ValueAnimator;
public final class f63 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k63 b;

    public f63(k63 k63Var, byte b) {
        this.a = b;
        this.b = k63Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k63 k63Var = this.b;
        switch (b) {
            case 0:
                k63Var.getClass();
                k63Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                k63Var.a.invalidate();
                return;
        }
    }
}
