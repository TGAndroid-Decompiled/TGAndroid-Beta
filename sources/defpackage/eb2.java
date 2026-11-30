package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class eb2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final ib2 c;
    public final View d;

    public eb2(ib2 ib2Var, View view, float f, byte b) {
        this.a = b;
        this.c = ib2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        ib2 ib2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1 cv1Var = ib2Var.F;
                eq0 eq0Var = (eq0) view;
                float measuredHeight = ((((ib2Var.G.getMeasuredHeight() - cv1Var.Q9) - cv1Var.Za) / 2.0f) - (eq0Var.getMeasuredHeight() / 2.0f)) + cv1Var.Q9;
                if (eq0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - eq0Var.getTop();
                }
                eq0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1 cv1Var2 = ib2Var.F;
                xdc xdcVar = (xdc) view;
                float measuredHeight2 = ((((ib2Var.G.getMeasuredHeight() - cv1Var2.Q9) - cv1Var2.Za) / 2.0f) - (xdcVar.getMeasuredHeight() / 2.0f)) + cv1Var2.Q9;
                if (xdcVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - xdcVar.getTop();
                }
                xdcVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
