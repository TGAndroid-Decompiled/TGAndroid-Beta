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
                wu1 wu1Var = jb2Var.F;
                sr0 sr0Var = (sr0) view;
                float measuredHeight = ((((jb2Var.G.getMeasuredHeight() - wu1Var.Y9) - wu1Var.kb) / 2.0f) - (sr0Var.getMeasuredHeight() / 2.0f)) + wu1Var.Y9;
                if (sr0Var.getTop() > measuredHeight) {
                    f2 = measuredHeight - sr0Var.getTop();
                }
                sr0Var.setTranslationY((f2 * floatValue) + ((1.0f - floatValue) * f));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1 wu1Var2 = jb2Var.F;
                gif gifVar = (gif) view;
                float measuredHeight2 = ((((jb2Var.G.getMeasuredHeight() - wu1Var2.Y9) - wu1Var2.kb) / 2.0f) - (gifVar.getMeasuredHeight() / 2.0f)) + wu1Var2.Y9;
                if (gifVar.getTop() > measuredHeight2) {
                    f2 = measuredHeight2 - gifVar.getTop();
                }
                gifVar.setTranslationY((f2 * floatValue2) + ((1.0f - floatValue2) * f));
                return;
        }
    }
}
