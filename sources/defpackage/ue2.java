package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ue2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final ye2 c;
    public final View d;

    public ue2(ye2 ye2Var, View view, float f, byte b) {
        this.a = b;
        this.c = ye2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        ye2 ye2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1 rx1Var = ye2Var.F;
                ys0 ys0Var = (ys0) view;
                float measuredHeight = ((((ye2Var.G.getMeasuredHeight() - rx1Var.Y9) - rx1Var.kb) / 2.0f) - (ys0Var.getMeasuredHeight() / 2.0f)) + rx1Var.Y9;
                if (ys0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - ys0Var.getTop();
                }
                ys0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1 rx1Var2 = ye2Var.F;
                ufe ufeVar = (ufe) view;
                float measuredHeight2 = ((((ye2Var.G.getMeasuredHeight() - rx1Var2.Y9) - rx1Var2.kb) / 2.0f) - (ufeVar.getMeasuredHeight() / 2.0f)) + rx1Var2.Y9;
                if (ufeVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - ufeVar.getTop();
                }
                ufeVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
