package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class lc2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final pc2 c;
    public final View d;

    public lc2(pc2 pc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = pc2Var;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        float f2 = 0.0f;
        View view = this.d;
        pc2 pc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1 bw1Var = pc2Var.F;
                br0 br0Var = (br0) view;
                float measuredHeight = ((((pc2Var.G.getMeasuredHeight() - bw1Var.R9) - bw1Var.ab) / 2.0f) - (br0Var.getMeasuredHeight() / 2.0f)) + bw1Var.R9;
                if (br0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - br0Var.getTop();
                }
                br0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1 bw1Var2 = pc2Var.F;
                ghc ghcVar = (ghc) view;
                float measuredHeight2 = ((((pc2Var.G.getMeasuredHeight() - bw1Var2.R9) - bw1Var2.ab) / 2.0f) - (ghcVar.getMeasuredHeight() / 2.0f)) + bw1Var2.R9;
                if (ghcVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - ghcVar.getTop();
                }
                ghcVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
