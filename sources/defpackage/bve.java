package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class bve implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nve b;

    public bve(nve nveVar, byte b) {
        this.a = b;
        this.b = nveVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        nve nveVar = this.b;
        switch (b) {
            case 0:
                nveVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nveVar.d0 = floatValue;
                qje qjeVar = nveVar.V;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                qjeVar.setVisibility(i);
                qjeVar.setAlpha(floatValue);
                qjeVar.setTranslationY((1.0f - floatValue) * (-nm.M(8.0f)));
                nveVar.b(floatValue);
                int M = nm.M(100.0f) + nm.m + ((int) (nm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) nveVar.r.getLayoutParams()).topMargin = M;
                View view = nveVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                nveVar.h.requestLayout();
                return;
            default:
                nveVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
