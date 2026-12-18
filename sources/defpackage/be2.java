package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class be2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final fe2 c;
    public final View d;

    public be2(fe2 fe2Var, View view, float f, byte b) {
        this.a = b;
        this.c = fe2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        fe2 fe2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1 zw1Var = fe2Var.F;
                ds0 ds0Var = (ds0) view;
                float measuredHeight = ((((fe2Var.G.getMeasuredHeight() - zw1Var.V9) - zw1Var.hb) / 2.0f) - (ds0Var.getMeasuredHeight() / 2.0f)) + zw1Var.V9;
                if (ds0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - ds0Var.getTop();
                }
                ds0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1 zw1Var2 = fe2Var.F;
                huc hucVar = (huc) view;
                float measuredHeight2 = ((((fe2Var.G.getMeasuredHeight() - zw1Var2.V9) - zw1Var2.hb) / 2.0f) - (hucVar.getMeasuredHeight() / 2.0f)) + zw1Var2.V9;
                if (hucVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - hucVar.getTop();
                }
                hucVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
