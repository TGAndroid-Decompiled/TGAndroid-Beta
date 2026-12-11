package defpackage;

import android.animation.ValueAnimator;
public final class un9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ko9 b;

    public un9(ko9 ko9Var, byte b) {
        this.a = b;
        this.b = ko9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ko9 ko9Var = this.b;
        switch (b) {
            case 0:
                ko9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko9Var.B0();
                ko9Var.Q.setTranslationX(am.X1(ko9Var.J, ko9Var.H[0] - ko9Var.I[0], 0));
                ko9Var.Q.setTranslationY(am.X1(ko9Var.J, ko9Var.H[1] - ko9Var.I[1], 0));
                ko9Var.P.invalidate();
                return;
            default:
                ko9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko9Var.d0();
                return;
        }
    }
}
