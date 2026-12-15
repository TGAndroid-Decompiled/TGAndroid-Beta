package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class euc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final guc c;

    public euc(guc gucVar, float f, float f2) {
        this.c = gucVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        guc gucVar = this.c;
        if (!gucVar.Q) {
            ValueAnimator valueAnimator = gucVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(gucVar.K, 0.0f);
            gucVar.e0 = ofFloat;
            ofFloat.addUpdateListener(gucVar.f0);
            gucVar.e0.setDuration(300L);
            gucVar.e0.start();
            float measuredWidth = this.a - ((gucVar.getMeasuredWidth() - (gucVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((gucVar.getMeasuredHeight() - (gucVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            gucVar.getViewTreeObserver().removeOnPreDrawListener(this);
            gucVar.setTranslationX(measuredWidth);
            gucVar.setTranslationY(measuredHeight);
            gucVar.setScaleX(0.23f);
            gucVar.setScaleY(0.23f);
            gucVar.animate().setListener(null).cancel();
            gucVar.animate().setListener(new icb(this, (byte) 27)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(f73.f).start();
            return false;
        }
        gucVar.N = false;
        gucVar.requestLayout();
        return false;
    }
}
