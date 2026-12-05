package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class m7c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z7c b;

    public m7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                z7cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z7cVar.a0 = floatValue;
                bwb bwbVar = z7cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                bwbVar.setVisibility(i);
                bwbVar.setAlpha(floatValue);
                bwbVar.setTranslationY((1.0f - floatValue) * (-pl.M(8.0f)));
                z7cVar.b(floatValue);
                int M = pl.M(100.0f) + pl.m + ((int) (pl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) z7cVar.r.getLayoutParams()).topMargin = M;
                View view = z7cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                z7cVar.h.requestLayout();
                return;
            default:
                z7cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
