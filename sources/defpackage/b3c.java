package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
public final class b3c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o3c b;

    public b3c(o3c o3cVar, byte b) {
        this.a = b;
        this.b = o3cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        o3c o3cVar = this.b;
        switch (b) {
            case 0:
                o3cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o3cVar.a0 = floatValue;
                srb srbVar = o3cVar.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                srbVar.setVisibility(i);
                srbVar.setAlpha(floatValue);
                srbVar.setTranslationY((1.0f - floatValue) * (-hm.L(8.0f)));
                o3cVar.b(floatValue);
                int L = hm.L(100.0f) + hm.m + ((int) (hm.L(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) o3cVar.r.getLayoutParams()).topMargin = L;
                View view = o3cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = L;
                }
                o3cVar.h.requestLayout();
                return;
            default:
                o3cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
