package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class f5c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s5c b;

    public f5c(s5c s5cVar, byte b) {
        this.a = b;
        this.b = s5cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        s5c s5cVar = this.b;
        switch (b) {
            case 0:
                s5cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s5cVar.a0 = floatValue;
                utb utbVar = s5cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                utbVar.setVisibility(i);
                utbVar.setAlpha(floatValue);
                utbVar.setTranslationY((1.0f - floatValue) * (-gl.M(8.0f)));
                s5cVar.b(floatValue);
                int M = gl.M(100.0f) + gl.m + ((int) (gl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) s5cVar.r.getLayoutParams()).topMargin = M;
                View view = s5cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                s5cVar.h.requestLayout();
                return;
            default:
                s5cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
