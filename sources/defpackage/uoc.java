package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class uoc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final woc c;

    public uoc(woc wocVar, float f, float f2) {
        this.c = wocVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        woc wocVar = this.c;
        if (!wocVar.Q) {
            ValueAnimator valueAnimator = wocVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(wocVar.K, 0.0f);
            wocVar.e0 = ofFloat;
            ofFloat.addUpdateListener(wocVar.f0);
            wocVar.e0.setDuration(300L);
            wocVar.e0.start();
            float measuredWidth = this.a - ((wocVar.getMeasuredWidth() - (wocVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((wocVar.getMeasuredHeight() - (wocVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            wocVar.getViewTreeObserver().removeOnPreDrawListener(this);
            wocVar.setTranslationX(measuredWidth);
            wocVar.setTranslationY(measuredHeight);
            wocVar.setScaleX(0.23f);
            wocVar.setScaleY(0.23f);
            wocVar.animate().setListener(null).cancel();
            wocVar.animate().setListener(new neb(this, (byte) 20)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(q53.f).start();
            return false;
        }
        wocVar.N = false;
        wocVar.requestLayout();
        return false;
    }
}
