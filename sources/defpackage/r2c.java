package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class r2c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e3c b;

    public r2c(e3c e3cVar, byte b) {
        this.a = b;
        this.b = e3cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        e3c e3cVar = this.b;
        switch (b) {
            case 0:
                e3cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e3cVar.a0 = floatValue;
                frb frbVar = e3cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                frbVar.setVisibility(i);
                frbVar.setAlpha(floatValue);
                frbVar.setTranslationY((1.0f - floatValue) * (-gl.M(8.0f)));
                e3cVar.b(floatValue);
                int M = gl.M(100.0f) + gl.m + ((int) (gl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) e3cVar.r.getLayoutParams()).topMargin = M;
                View view = e3cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                e3cVar.h.requestLayout();
                return;
            default:
                e3cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
