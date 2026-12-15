package defpackage;

import android.animation.ValueAnimator;
public final class uj4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bk4 b;

    public uj4(bk4 bk4Var, byte b) {
        this.a = b;
        this.b = bk4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bk4 bk4Var = this.b;
        switch (b) {
            case 0:
                bk4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bk4Var.invalidate();
                return;
            default:
                bk4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bk4Var.invalidate();
                return;
        }
    }
}
