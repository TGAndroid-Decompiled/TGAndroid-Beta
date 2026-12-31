package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class p6f implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b7f b;

    public p6f(b7f b7fVar, byte b) {
        this.a = b;
        this.b = b7fVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        b7f b7fVar = this.b;
        switch (b) {
            case 0:
                b7fVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b7fVar.d0 = floatValue;
                pve pveVar = b7fVar.V;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                pveVar.setVisibility(i);
                pveVar.setAlpha(floatValue);
                pveVar.setTranslationY((1.0f - floatValue) * (-pm.M(8.0f)));
                b7fVar.b(floatValue);
                int M = pm.M(100.0f) + pm.m + ((int) (pm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) b7fVar.r.getLayoutParams()).topMargin = M;
                View view = b7fVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                b7fVar.h.requestLayout();
                return;
            default:
                b7fVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
