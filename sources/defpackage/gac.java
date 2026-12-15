package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class gac implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sac b;

    public gac(sac sacVar, byte b) {
        this.a = b;
        this.b = sacVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        sac sacVar = this.b;
        switch (b) {
            case 0:
                sacVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sacVar.a0 = floatValue;
                syb sybVar = sacVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                sybVar.setVisibility(i);
                sybVar.setAlpha(floatValue);
                sybVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                sacVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) sacVar.r.getLayoutParams()).topMargin = M;
                View view = sacVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                sacVar.h.requestLayout();
                return;
            default:
                sacVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
