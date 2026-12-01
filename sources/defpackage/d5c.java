package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class d5c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q5c b;

    public d5c(q5c q5cVar, byte b) {
        this.a = b;
        this.b = q5cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        q5c q5cVar = this.b;
        switch (b) {
            case 0:
                q5cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q5cVar.a0 = floatValue;
                stb stbVar = q5cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                stbVar.setVisibility(i);
                stbVar.setAlpha(floatValue);
                stbVar.setTranslationY((1.0f - floatValue) * (-gl.M(8.0f)));
                q5cVar.b(floatValue);
                int M = gl.M(100.0f) + gl.m + ((int) (gl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) q5cVar.r.getLayoutParams()).topMargin = M;
                View view = q5cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                q5cVar.h.requestLayout();
                return;
            default:
                q5cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
