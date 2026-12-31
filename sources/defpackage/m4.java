package defpackage;

import android.animation.ValueAnimator;
public final class m4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q4 b;

    public m4(q4 q4Var, byte b) {
        this.a = b;
        this.b = q4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q4 q4Var = this.b;
        switch (b) {
            case 0:
                q4Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q4Var.invalidate();
                q4Var.S = null;
                return;
            case 1:
                q4Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q4Var.invalidate();
                q4Var.T = null;
                return;
            default:
                q4Var.d0.b(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
        }
    }
}
