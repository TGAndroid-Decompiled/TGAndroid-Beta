package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class m8c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z8c b;

    public m8c(z8c z8cVar, byte b) {
        this.a = b;
        this.b = z8cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        z8c z8cVar = this.b;
        switch (b) {
            case 0:
                z8cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z8cVar.a0 = floatValue;
                dxb dxbVar = z8cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                dxbVar.setVisibility(i);
                dxbVar.setAlpha(floatValue);
                dxbVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                z8cVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) z8cVar.r.getLayoutParams()).topMargin = M;
                View view = z8cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                z8cVar.h.requestLayout();
                return;
            default:
                z8cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
