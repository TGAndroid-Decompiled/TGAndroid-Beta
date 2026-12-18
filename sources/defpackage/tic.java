package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class tic implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fjc b;

    public tic(fjc fjcVar, byte b) {
        this.a = b;
        this.b = fjcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        fjc fjcVar = this.b;
        switch (b) {
            case 0:
                fjcVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fjcVar.d0 = floatValue;
                a7c a7cVar = fjcVar.V;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                a7cVar.setVisibility(i);
                a7cVar.setAlpha(floatValue);
                a7cVar.setTranslationY((1.0f - floatValue) * (-cm.M(8.0f)));
                fjcVar.b(floatValue);
                int M = cm.M(100.0f) + cm.m + ((int) (cm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) fjcVar.r.getLayoutParams()).topMargin = M;
                View view = fjcVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                fjcVar.h.requestLayout();
                return;
            default:
                fjcVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
