package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class vc2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final zc2 c;
    public final View d;

    public vc2(zc2 zc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = zc2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        zc2 zc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1 kw1Var = zc2Var.F;
                mr0 mr0Var = (mr0) view;
                float measuredHeight = ((((zc2Var.G.getMeasuredHeight() - kw1Var.R9) - kw1Var.ab) / 2.0f) - (mr0Var.getMeasuredHeight() / 2.0f)) + kw1Var.R9;
                if (mr0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - mr0Var.getTop();
                }
                mr0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1 kw1Var2 = zc2Var.F;
                wjc wjcVar = (wjc) view;
                float measuredHeight2 = ((((zc2Var.G.getMeasuredHeight() - kw1Var2.R9) - kw1Var2.ab) / 2.0f) - (wjcVar.getMeasuredHeight() / 2.0f)) + kw1Var2.R9;
                if (wjcVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - wjcVar.getTop();
                }
                wjcVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
