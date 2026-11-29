package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class umc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final wmc c;

    public umc(wmc wmcVar, float f, float f2) {
        this.c = wmcVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        wmc wmcVar = this.c;
        if (!wmcVar.Q) {
            ValueAnimator valueAnimator = wmcVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(wmcVar.K, 0.0f);
            wmcVar.e0 = ofFloat;
            ofFloat.addUpdateListener(wmcVar.f0);
            wmcVar.e0.setDuration(300L);
            wmcVar.e0.start();
            float measuredWidth = this.a - ((wmcVar.getMeasuredWidth() - (wmcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((wmcVar.getMeasuredHeight() - (wmcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            wmcVar.getViewTreeObserver().removeOnPreDrawListener(this);
            wmcVar.setTranslationX(measuredWidth);
            wmcVar.setTranslationY(measuredHeight);
            wmcVar.setScaleX(0.23f);
            wmcVar.setScaleY(0.23f);
            wmcVar.animate().setListener(null).cancel();
            wmcVar.animate().setListener(new ocb(this, (byte) 20)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(r53.f).start();
            return false;
        }
        wmcVar.N = false;
        wmcVar.requestLayout();
        return false;
    }
}
