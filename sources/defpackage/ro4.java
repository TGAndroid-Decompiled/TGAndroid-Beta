package defpackage;

import android.animation.ValueAnimator;
public final class ro4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zo4 b;

    public ro4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                zo4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo4Var.invalidate();
                return;
            default:
                zo4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo4Var.invalidate();
                return;
        }
    }
}
