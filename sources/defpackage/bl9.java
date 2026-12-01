package defpackage;

import android.animation.ValueAnimator;
public final class bl9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ql9 b;

    public bl9(ql9 ql9Var, byte b) {
        this.a = b;
        this.b = ql9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ql9 ql9Var = this.b;
        switch (b) {
            case 0:
                ql9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ql9Var.z0();
                ql9Var.Q.setTranslationX(gl.V1(ql9Var.J, ql9Var.H[0] - ql9Var.I[0], 0));
                ql9Var.Q.setTranslationY(gl.V1(ql9Var.J, ql9Var.H[1] - ql9Var.I[1], 0));
                ql9Var.P.invalidate();
                return;
            default:
                ql9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ql9Var.b0();
                return;
        }
    }
}
