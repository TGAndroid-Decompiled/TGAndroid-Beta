package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class utc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final wtc c;

    public utc(wtc wtcVar, float f, float f2) {
        this.c = wtcVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        wtc wtcVar = this.c;
        if (!wtcVar.Q) {
            ValueAnimator valueAnimator = wtcVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(wtcVar.K, 0.0f);
            wtcVar.e0 = ofFloat;
            ofFloat.addUpdateListener(wtcVar.f0);
            wtcVar.e0.setDuration(300L);
            wtcVar.e0.start();
            float measuredWidth = this.a - ((wtcVar.getMeasuredWidth() - (wtcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((wtcVar.getMeasuredHeight() - (wtcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            wtcVar.getViewTreeObserver().removeOnPreDrawListener(this);
            wtcVar.setTranslationX(measuredWidth);
            wtcVar.setTranslationY(measuredHeight);
            wtcVar.setScaleX(0.23f);
            wtcVar.setScaleY(0.23f);
            wtcVar.animate().setListener(null).cancel();
            wtcVar.animate().setListener(new ecb(this, (byte) 27)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(f73.f).start();
            return false;
        }
        wtcVar.N = false;
        wtcVar.requestLayout();
        return false;
    }
}
