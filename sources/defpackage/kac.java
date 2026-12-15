package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class kac implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wac b;

    public kac(wac wacVar, byte b) {
        this.a = b;
        this.b = wacVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        wac wacVar = this.b;
        switch (b) {
            case 0:
                wacVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wacVar.a0 = floatValue;
                wyb wybVar = wacVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                wybVar.setVisibility(i);
                wybVar.setAlpha(floatValue);
                wybVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                wacVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) wacVar.r.getLayoutParams()).topMargin = M;
                View view = wacVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                wacVar.h.requestLayout();
                return;
            default:
                wacVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
