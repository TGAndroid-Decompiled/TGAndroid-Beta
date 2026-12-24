package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class cf2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final gf2 c;
    public final View d;

    public cf2(gf2 gf2Var, View view, float f, byte b) {
        this.a = b;
        this.c = gf2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        gf2 gf2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1 yx1Var = gf2Var.F;
                dt0 dt0Var = (dt0) view;
                float measuredHeight = ((((gf2Var.G.getMeasuredHeight() - yx1Var.X9) - yx1Var.jb) / 2.0f) - (dt0Var.getMeasuredHeight() / 2.0f)) + yx1Var.X9;
                if (dt0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - dt0Var.getTop();
                }
                dt0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1 yx1Var2 = gf2Var.F;
                pwc pwcVar = (pwc) view;
                float measuredHeight2 = ((((gf2Var.G.getMeasuredHeight() - yx1Var2.X9) - yx1Var2.jb) / 2.0f) - (pwcVar.getMeasuredHeight() / 2.0f)) + yx1Var2.X9;
                if (pwcVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - pwcVar.getTop();
                }
                pwcVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
