package defpackage;

import android.animation.ValueAnimator;
public final class bq9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qq9 b;

    public bq9(qq9 qq9Var, byte b) {
        this.a = b;
        this.b = qq9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qq9 qq9Var = this.b;
        switch (b) {
            case 0:
                qq9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qq9Var.I0();
                qq9Var.T.setTranslationX(nm.Y1(qq9Var.M, qq9Var.K[0] - qq9Var.L[0], 0));
                qq9Var.T.setTranslationY(nm.Y1(qq9Var.M, qq9Var.K[1] - qq9Var.L[1], 0));
                qq9Var.S.invalidate();
                return;
            default:
                qq9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qq9Var.k0();
                return;
        }
    }
}
