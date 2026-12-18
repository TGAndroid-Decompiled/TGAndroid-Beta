package defpackage;

import android.animation.ValueAnimator;
public final class dw9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tw9 b;

    public dw9(tw9 tw9Var, byte b) {
        this.a = b;
        this.b = tw9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tw9 tw9Var = this.b;
        switch (b) {
            case 0:
                tw9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tw9Var.I0();
                tw9Var.T.setTranslationX(cm.X1(tw9Var.M, tw9Var.K[0] - tw9Var.L[0], 0));
                tw9Var.T.setTranslationY(cm.X1(tw9Var.M, tw9Var.K[1] - tw9Var.L[1], 0));
                tw9Var.S.invalidate();
                return;
            default:
                tw9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tw9Var.j0();
                return;
        }
    }
}
