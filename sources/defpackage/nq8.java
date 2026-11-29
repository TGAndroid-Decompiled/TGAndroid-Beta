package defpackage;

import android.animation.ValueAnimator;
public final class nq8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sq8 b;

    public nq8(sq8 sq8Var, byte b) {
        this.a = b;
        this.b = sq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sq8 sq8Var = this.b;
        switch (b) {
            case 0:
                sq8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq8Var.invalidate();
                return;
            case 1:
                sq8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float L = sq8Var.J + hm.L(28.0f);
                float L2 = sq8Var.K + hm.L(52.0f);
                float f = sq8Var.E;
                sq8Var.H = L - (L * f);
                sq8Var.I = L2 - (f * L2);
                sq8Var.invalidate();
                return;
            case 2:
                sq8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int L3 = (hm.q.x - hm.L(36.0f)) - hm.L(52.0f);
                qq8 qq8Var = sq8Var.c;
                qq8Var.getLayoutParams().width = hm.L(52.0f) + ((int) (L3 * sq8Var.F));
                qq8Var.requestLayout();
                return;
            default:
                sq8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq8Var.e();
                return;
        }
    }
}
