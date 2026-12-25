package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class njc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zjc b;

    public njc(zjc zjcVar, byte b) {
        this.a = b;
        this.b = zjcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        zjc zjcVar = this.b;
        switch (b) {
            case 0:
                zjcVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zjcVar.d0 = floatValue;
                t7c t7cVar = zjcVar.V;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                t7cVar.setVisibility(i);
                t7cVar.setAlpha(floatValue);
                t7cVar.setTranslationY((1.0f - floatValue) * (-cn.M(8.0f)));
                zjcVar.b(floatValue);
                int M = cn.M(100.0f) + cn.m + ((int) (cn.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) zjcVar.r.getLayoutParams()).topMargin = M;
                View view = zjcVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                zjcVar.h.requestLayout();
                return;
            default:
                zjcVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
