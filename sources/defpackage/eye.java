package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class eye implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rye b;

    public eye(rye ryeVar, byte b) {
        this.a = b;
        this.b = ryeVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        rye ryeVar = this.b;
        switch (b) {
            case 0:
                ryeVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ryeVar.d0 = floatValue;
                ome omeVar = ryeVar.V;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                omeVar.setVisibility(i);
                omeVar.setAlpha(floatValue);
                omeVar.setTranslationY((1.0f - floatValue) * (-nm.M(8.0f)));
                ryeVar.b(floatValue);
                int M = nm.M(100.0f) + nm.m + ((int) (nm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) ryeVar.r.getLayoutParams()).topMargin = M;
                View view = ryeVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                ryeVar.h.requestLayout();
                return;
            default:
                ryeVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
