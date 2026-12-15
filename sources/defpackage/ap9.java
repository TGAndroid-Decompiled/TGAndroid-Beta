package defpackage;

import android.animation.ValueAnimator;
public final class ap9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pp9 b;

    public ap9(pp9 pp9Var, byte b) {
        this.a = b;
        this.b = pp9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pp9 pp9Var = this.b;
        switch (b) {
            case 0:
                pp9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pp9Var.B0();
                pp9Var.Q.setTranslationX(bm.X1(pp9Var.J, pp9Var.H[0] - pp9Var.I[0], 0));
                pp9Var.Q.setTranslationY(bm.X1(pp9Var.J, pp9Var.H[1] - pp9Var.I[1], 0));
                pp9Var.P.invalidate();
                return;
            default:
                pp9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pp9Var.d0();
                return;
        }
    }
}
