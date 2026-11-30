package defpackage;

import android.animation.ValueAnimator;
public final class d62 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h62 b;

    public d62(h62 h62Var, byte b) {
        this.a = b;
        this.b = h62Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h62 h62Var = this.b;
        switch (b) {
            case 0:
                h62Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h62Var.invalidate();
                return;
            default:
                h62Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h62Var.invalidate();
                return;
        }
    }
}
