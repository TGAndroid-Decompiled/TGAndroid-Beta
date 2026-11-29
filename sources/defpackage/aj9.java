package defpackage;

import android.animation.ValueAnimator;
public final class aj9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qj9 b;

    public aj9(qj9 qj9Var, byte b) {
        this.a = b;
        this.b = qj9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qj9 qj9Var = this.b;
        switch (b) {
            case 0:
                qj9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj9Var.A0();
                qj9Var.Q.setTranslationX(hm.U1(qj9Var.J, qj9Var.H[0] - qj9Var.I[0], 0));
                qj9Var.Q.setTranslationY(hm.U1(qj9Var.J, qj9Var.H[1] - qj9Var.I[1], 0));
                qj9Var.P.invalidate();
                return;
            default:
                qj9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj9Var.c0();
                return;
        }
    }
}
