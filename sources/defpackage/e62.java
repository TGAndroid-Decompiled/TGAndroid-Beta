package defpackage;

import android.animation.ValueAnimator;
public final class e62 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i62 b;

    public e62(i62 i62Var, byte b) {
        this.a = b;
        this.b = i62Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                i62Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i62Var.invalidate();
                return;
            default:
                i62Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i62Var.invalidate();
                return;
        }
    }
}
