package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class bf2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final ff2 c;
    public final View d;

    public bf2(ff2 ff2Var, View view, float f, byte b) {
        this.a = b;
        this.c = ff2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        ff2 ff2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1 wx1Var = ff2Var.F;
                ct0 ct0Var = (ct0) view;
                float measuredHeight = ((((ff2Var.G.getMeasuredHeight() - wx1Var.X9) - wx1Var.jb) / 2.0f) - (ct0Var.getMeasuredHeight() / 2.0f)) + wx1Var.X9;
                if (ct0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - ct0Var.getTop();
                }
                ct0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1 wx1Var2 = ff2Var.F;
                gvc gvcVar = (gvc) view;
                float measuredHeight2 = ((((ff2Var.G.getMeasuredHeight() - wx1Var2.X9) - wx1Var2.jb) / 2.0f) - (gvcVar.getMeasuredHeight() / 2.0f)) + wx1Var2.X9;
                if (gvcVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - gvcVar.getTop();
                }
                gvcVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
