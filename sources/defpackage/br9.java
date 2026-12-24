package defpackage;

import android.animation.ValueAnimator;
public final class br9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sr9 b;

    public br9(sr9 sr9Var, byte b) {
        this.a = b;
        this.b = sr9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sr9 sr9Var = this.b;
        switch (b) {
            case 0:
                sr9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sr9Var.B0();
                sr9Var.Q.setTranslationX(bm.Y1(sr9Var.J, sr9Var.H[0] - sr9Var.I[0], 0));
                sr9Var.Q.setTranslationY(bm.Y1(sr9Var.J, sr9Var.H[1] - sr9Var.I[1], 0));
                sr9Var.P.invalidate();
                return;
            default:
                sr9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sr9Var.c0();
                return;
        }
    }
}
