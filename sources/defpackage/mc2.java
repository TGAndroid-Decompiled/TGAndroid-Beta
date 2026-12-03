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
                cw1 cw1Var = qc2Var.F;
                cr0 cr0Var = (cr0) view;
                float measuredHeight = ((((qc2Var.G.getMeasuredHeight() - cw1Var.R9) - cw1Var.ab) / 2.0f) - (cr0Var.getMeasuredHeight() / 2.0f)) + cw1Var.R9;
                if (cr0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - cr0Var.getTop();
                }
                cr0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1 cw1Var2 = qc2Var.F;
                ghc ghcVar = (ghc) view;
                float measuredHeight2 = ((((qc2Var.G.getMeasuredHeight() - cw1Var2.R9) - cw1Var2.ab) / 2.0f) - (ghcVar.getMeasuredHeight() / 2.0f)) + cw1Var2.R9;
                if (ghcVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - ghcVar.getTop();
                }
                ghcVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
