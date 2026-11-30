package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class fb2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final jb2 c;
    public final View d;

    public fb2(jb2 jb2Var, View view, float f, byte b) {
        this.a = b;
        this.c = jb2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        jb2 jb2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1 cv1Var = jb2Var.F;
                eq0 eq0Var = (eq0) view;
                float measuredHeight = ((((jb2Var.G.getMeasuredHeight() - cv1Var.R9) - cv1Var.ab) / 2.0f) - (eq0Var.getMeasuredHeight() / 2.0f)) + cv1Var.R9;
                if (eq0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - eq0Var.getTop();
                }
                eq0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1 cv1Var2 = jb2Var.F;
                efc efcVar = (efc) view;
                float measuredHeight2 = ((((jb2Var.G.getMeasuredHeight() - cv1Var2.R9) - cv1Var2.ab) / 2.0f) - (efcVar.getMeasuredHeight() / 2.0f)) + cv1Var2.R9;
                if (efcVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - efcVar.getTop();
                }
                efcVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
