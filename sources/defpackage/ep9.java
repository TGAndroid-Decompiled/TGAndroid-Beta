package defpackage;

import android.animation.ValueAnimator;
public final class ep9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final up9 b;

    public ep9(up9 up9Var, byte b) {
        this.a = b;
        this.b = up9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        up9 up9Var = this.b;
        switch (b) {
            case 0:
                up9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up9Var.B0();
                up9Var.Q.setTranslationX(bm.X1(up9Var.J, up9Var.H[0] - up9Var.I[0], 0));
                up9Var.Q.setTranslationY(bm.X1(up9Var.J, up9Var.H[1] - up9Var.I[1], 0));
                up9Var.P.invalidate();
                return;
            default:
                up9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up9Var.d0();
                return;
        }
    }
}
