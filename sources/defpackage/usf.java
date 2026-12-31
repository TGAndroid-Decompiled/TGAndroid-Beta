package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class usf implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final wsf c;

    public usf(wsf wsfVar, float f, float f2) {
        this.c = wsfVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        wsf wsfVar = this.c;
        if (!wsfVar.T) {
            ValueAnimator valueAnimator = wsfVar.h0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(wsfVar.N, 0.0f);
            wsfVar.h0 = ofFloat;
            ofFloat.addUpdateListener(wsfVar.i0);
            wsfVar.h0.setDuration(300L);
            wsfVar.h0.start();
            float measuredWidth = this.a - ((wsfVar.getMeasuredWidth() - (wsfVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((wsfVar.getMeasuredHeight() - (wsfVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            wsfVar.getViewTreeObserver().removeOnPreDrawListener(this);
            wsfVar.setTranslationX(measuredWidth);
            wsfVar.setTranslationY(measuredHeight);
            wsfVar.setScaleX(0.23f);
            wsfVar.setScaleY(0.23f);
            wsfVar.animate().setListener(null).cancel();
            wsfVar.animate().setListener(new jsf(this, (byte) 1)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(t43.f).start();
            return false;
        }
        wsfVar.Q = false;
        wsfVar.requestLayout();
        return false;
    }
}
