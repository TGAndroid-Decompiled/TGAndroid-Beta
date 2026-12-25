package defpackage;

import android.animation.ValueAnimator;
public final class qo1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wx1 b;

    public qo1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.id();
                return;
            case 1:
                wx1Var.mb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.T7();
                return;
            case 2:
                wx1Var.mb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.T7();
                return;
            case 3:
                wx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.id();
                return;
            default:
                wx1Var.i9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw1 jw1Var = wx1Var.q1;
                if (jw1Var != null) {
                    jw1Var.invalidate();
                    wx1Var.E0.invalidate();
                    return;
                }
                return;
        }
    }
}
