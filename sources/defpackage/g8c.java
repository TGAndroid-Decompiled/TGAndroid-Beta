package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class g8c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s8c b;

    public g8c(s8c s8cVar, byte b) {
        this.a = b;
        this.b = s8cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        s8c s8cVar = this.b;
        switch (b) {
            case 0:
                s8cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s8cVar.a0 = floatValue;
                zwb zwbVar = s8cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                zwbVar.setVisibility(i);
                zwbVar.setAlpha(floatValue);
                zwbVar.setTranslationY((1.0f - floatValue) * (-am.M(8.0f)));
                s8cVar.b(floatValue);
                int M = am.M(100.0f) + am.m + ((int) (am.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) s8cVar.r.getLayoutParams()).topMargin = M;
                View view = s8cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                s8cVar.h.requestLayout();
                return;
            default:
                s8cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
