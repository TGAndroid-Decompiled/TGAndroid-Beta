package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class a5c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n5c b;

    public a5c(n5c n5cVar, byte b) {
        this.a = b;
        this.b = n5cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        n5c n5cVar = this.b;
        switch (b) {
            case 0:
                n5cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n5cVar.a0 = floatValue;
                ptb ptbVar = n5cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                ptbVar.setVisibility(i);
                ptbVar.setAlpha(floatValue);
                ptbVar.setTranslationY((1.0f - floatValue) * (-gl.M(8.0f)));
                n5cVar.b(floatValue);
                int M = gl.M(100.0f) + gl.m + ((int) (gl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) n5cVar.r.getLayoutParams()).topMargin = M;
                View view = n5cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                n5cVar.h.requestLayout();
                return;
            default:
                n5cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
