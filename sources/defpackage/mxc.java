package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class mxc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final oxc c;

    public mxc(oxc oxcVar, float f, float f2) {
        this.c = oxcVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        oxc oxcVar = this.c;
        if (!oxcVar.Q) {
            ValueAnimator valueAnimator = oxcVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(oxcVar.K, 0.0f);
            oxcVar.e0 = ofFloat;
            ofFloat.addUpdateListener(oxcVar.f0);
            oxcVar.e0.setDuration(300L);
            oxcVar.e0.start();
            float measuredWidth = this.a - ((oxcVar.getMeasuredWidth() - (oxcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((oxcVar.getMeasuredHeight() - (oxcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            oxcVar.getViewTreeObserver().removeOnPreDrawListener(this);
            oxcVar.setTranslationX(measuredWidth);
            oxcVar.setTranslationY(measuredHeight);
            oxcVar.setScaleX(0.23f);
            oxcVar.setScaleY(0.23f);
            oxcVar.animate().setListener(null).cancel();
            oxcVar.animate().setListener(new eeb(this, (byte) 27)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(a73.f).start();
            return false;
        }
        oxcVar.N = false;
        oxcVar.requestLayout();
        return false;
    }
}
