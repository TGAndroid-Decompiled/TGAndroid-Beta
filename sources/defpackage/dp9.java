package defpackage;

import android.animation.ValueAnimator;
public final class dp9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tp9 b;

    public dp9(tp9 tp9Var, byte b) {
        this.a = b;
        this.b = tp9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tp9 tp9Var = this.b;
        switch (b) {
            case 0:
                tp9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp9Var.B0();
                tp9Var.Q.setTranslationX(bm.X1(tp9Var.J, tp9Var.H[0] - tp9Var.I[0], 0));
                tp9Var.Q.setTranslationY(bm.X1(tp9Var.J, tp9Var.H[1] - tp9Var.I[1], 0));
                tp9Var.P.invalidate();
                return;
            default:
                tp9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp9Var.d0();
                return;
        }
    }
}
