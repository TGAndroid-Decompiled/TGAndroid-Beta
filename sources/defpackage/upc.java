package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class upc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final wpc c;

    public upc(wpc wpcVar, float f, float f2) {
        this.c = wpcVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        wpc wpcVar = this.c;
        if (!wpcVar.Q) {
            ValueAnimator valueAnimator = wpcVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(wpcVar.K, 0.0f);
            wpcVar.e0 = ofFloat;
            ofFloat.addUpdateListener(wpcVar.f0);
            wpcVar.e0.setDuration(300L);
            wpcVar.e0.start();
            float measuredWidth = this.a - ((wpcVar.getMeasuredWidth() - (wpcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((wpcVar.getMeasuredHeight() - (wpcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            wpcVar.getViewTreeObserver().removeOnPreDrawListener(this);
            wpcVar.setTranslationX(measuredWidth);
            wpcVar.setTranslationY(measuredHeight);
            wpcVar.setScaleX(0.23f);
            wpcVar.setScaleY(0.23f);
            wpcVar.animate().setListener(null).cancel();
            wpcVar.animate().setListener(new jfb(this, (byte) 20)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(j63.f).start();
            return false;
        }
        wpcVar.N = false;
        wpcVar.requestLayout();
        return false;
    }
}
