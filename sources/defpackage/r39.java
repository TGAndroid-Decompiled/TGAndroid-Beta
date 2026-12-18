package defpackage;

import android.animation.ValueAnimator;
public final class r39 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final w39 b;

    public r39(w39 w39Var, byte b) {
        this.a = b;
        this.b = w39Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w39 w39Var = this.b;
        switch (b) {
            case 0:
                w39Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w39Var.invalidate();
                return;
            case 1:
                w39Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = w39Var.M + cm.M(28.0f);
                float M2 = w39Var.N + cm.M(52.0f);
                float f = w39Var.H;
                w39Var.K = M - (M * f);
                w39Var.L = M2 - (f * M2);
                w39Var.invalidate();
                return;
            case 2:
                w39Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (cm.q.x - cm.M(36.0f)) - cm.M(52.0f);
                u39 u39Var = w39Var.c;
                u39Var.getLayoutParams().width = cm.M(52.0f) + ((int) (M3 * w39Var.I));
                u39Var.requestLayout();
                return;
            default:
                w39Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w39Var.e();
                return;
        }
    }
}
