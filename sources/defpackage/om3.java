package defpackage;

import android.animation.ValueAnimator;
public final class om3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qm3 b;

    public om3(qm3 qm3Var, byte b) {
        this.a = b;
        this.b = qm3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qm3 qm3Var = this.b;
        switch (b) {
            case 0:
                qm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qm3Var.requestLayout();
                mv2 mv2Var = qm3Var.c;
                if (mv2Var != null) {
                    mv2Var.accept(Float.valueOf(qm3Var.a));
                    return;
                }
                return;
            default:
                qm3Var.getClass();
                qm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qm3Var.requestLayout();
                mv2 mv2Var2 = qm3Var.c;
                if (mv2Var2 != null) {
                    mv2Var2.accept(Float.valueOf(qm3Var.a));
                    return;
                }
                return;
        }
    }
}
