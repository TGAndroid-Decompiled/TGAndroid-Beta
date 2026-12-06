package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class qc2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final uc2 c;
    public final View d;

    public qc2(uc2 uc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = uc2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        uc2 uc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1 gw1Var = uc2Var.F;
                hr0 hr0Var = (hr0) view;
                float measuredHeight = ((((uc2Var.G.getMeasuredHeight() - gw1Var.R9) - gw1Var.ab) / 2.0f) - (hr0Var.getMeasuredHeight() / 2.0f)) + gw1Var.R9;
                if (hr0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - hr0Var.getTop();
                }
                hr0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1 gw1Var2 = uc2Var.F;
                cjc cjcVar = (cjc) view;
                float measuredHeight2 = ((((uc2Var.G.getMeasuredHeight() - gw1Var2.R9) - gw1Var2.ab) / 2.0f) - (cjcVar.getMeasuredHeight() / 2.0f)) + gw1Var2.R9;
                if (cjcVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - cjcVar.getTop();
                }
                cjcVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
