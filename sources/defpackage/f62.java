package defpackage;

import android.animation.ValueAnimator;
public final class f62 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j62 b;

    public f62(j62 j62Var, byte b) {
        this.a = b;
        this.b = j62Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j62 j62Var = this.b;
        switch (b) {
            case 0:
                j62Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j62Var.invalidate();
                return;
            default:
                j62Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j62Var.invalidate();
                return;
        }
    }
}
