package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class iac implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uac b;

    public iac(uac uacVar, byte b) {
        this.a = b;
        this.b = uacVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        uac uacVar = this.b;
        switch (b) {
            case 0:
                uacVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uacVar.a0 = floatValue;
                uyb uybVar = uacVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                uybVar.setVisibility(i);
                uybVar.setAlpha(floatValue);
                uybVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                uacVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) uacVar.r.getLayoutParams()).topMargin = M;
                View view = uacVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                uacVar.h.requestLayout();
                return;
            default:
                uacVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
