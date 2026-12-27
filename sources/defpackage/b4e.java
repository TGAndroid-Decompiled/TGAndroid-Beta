package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class b4e implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n4e b;

    public b4e(n4e n4eVar, byte b) {
        this.a = b;
        this.b = n4eVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        n4e n4eVar = this.b;
        switch (b) {
            case 0:
                n4eVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n4eVar.d0 = floatValue;
                esd esdVar = n4eVar.V;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                esdVar.setVisibility(i);
                esdVar.setAlpha(floatValue);
                esdVar.setTranslationY((1.0f - floatValue) * (-an.M(8.0f)));
                n4eVar.b(floatValue);
                int M = an.M(100.0f) + an.m + ((int) (an.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) n4eVar.r.getLayoutParams()).topMargin = M;
                View view = n4eVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                n4eVar.h.requestLayout();
                return;
            default:
                n4eVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
