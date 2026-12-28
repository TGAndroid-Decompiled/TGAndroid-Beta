package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class mc2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final qc2 c;
    public final View d;

    public mc2(qc2 qc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = qc2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        qc2 qc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1 yv1Var = qc2Var.F;
                as0 as0Var = (as0) view;
                float measuredHeight = ((((qc2Var.G.getMeasuredHeight() - yv1Var.Y9) - yv1Var.kb) / 2.0f) - (as0Var.getMeasuredHeight() / 2.0f)) + yv1Var.Y9;
                if (as0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - as0Var.getTop();
                }
                as0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1 yv1Var2 = qc2Var.F;
                j6f j6fVar = (j6f) view;
                float measuredHeight2 = ((((qc2Var.G.getMeasuredHeight() - yv1Var2.Y9) - yv1Var2.kb) / 2.0f) - (j6fVar.getMeasuredHeight() / 2.0f)) + yv1Var2.Y9;
                if (j6fVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - j6fVar.getTop();
                }
                j6fVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
