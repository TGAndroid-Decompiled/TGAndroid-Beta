package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class bc2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final fc2 c;
    public final View d;

    public bc2(fc2 fc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = fc2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        fc2 fc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1 zv1Var = fc2Var.F;
                er0 er0Var = (er0) view;
                float measuredHeight = ((((fc2Var.G.getMeasuredHeight() - zv1Var.Q9) - zv1Var.Za) / 2.0f) - (er0Var.getMeasuredHeight() / 2.0f)) + zv1Var.Q9;
                if (er0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - er0Var.getTop();
                }
                er0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1 zv1Var2 = fc2Var.F;
                iec iecVar = (iec) view;
                float measuredHeight2 = ((((fc2Var.G.getMeasuredHeight() - zv1Var2.Q9) - zv1Var2.Za) / 2.0f) - (iecVar.getMeasuredHeight() / 2.0f)) + zv1Var2.Q9;
                if (iecVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - iecVar.getTop();
                }
                iecVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
