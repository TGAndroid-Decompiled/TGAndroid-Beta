package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class s7c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f8c b;

    public s7c(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                f8cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f8cVar.a0 = floatValue;
                iwb iwbVar = f8cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                iwbVar.setVisibility(i);
                iwbVar.setAlpha(floatValue);
                iwbVar.setTranslationY((1.0f - floatValue) * (-ul.M(8.0f)));
                f8cVar.b(floatValue);
                int M = ul.M(100.0f) + ul.m + ((int) (ul.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) f8cVar.r.getLayoutParams()).topMargin = M;
                View view = f8cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                f8cVar.h.requestLayout();
                return;
            default:
                f8cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
