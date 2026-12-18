package defpackage;

import android.animation.ValueAnimator;
public final class jc1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qc1 b;

    public jc1(qc1 qc1Var, byte b) {
        this.a = b;
        this.b = qc1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qc1 qc1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qc1Var.d0 = floatValue;
                qc1Var.b.setAlpha(1.0f - floatValue);
                if (qc1Var.b0 == 3) {
                    qc1Var.c.setAlpha(1.0f - qc1Var.d0);
                }
                qc1Var.w.setAlpha(1.0f - qc1Var.d0);
                qc1Var.y = (qc1Var.d0 * 0.25f) + 0.5f;
                qc1Var.fragmentView.invalidate();
                return;
            default:
                qc1Var.w.invalidate();
                return;
        }
    }
}
