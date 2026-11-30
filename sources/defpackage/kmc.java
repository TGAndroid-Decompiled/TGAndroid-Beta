package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class kmc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final mmc c;

    public kmc(mmc mmcVar, float f, float f2) {
        this.c = mmcVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        mmc mmcVar = this.c;
        if (!mmcVar.Q) {
            ValueAnimator valueAnimator = mmcVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(mmcVar.K, 0.0f);
            mmcVar.e0 = ofFloat;
            ofFloat.addUpdateListener(mmcVar.f0);
            mmcVar.e0.setDuration(300L);
            mmcVar.e0.start();
            float measuredWidth = this.a - ((mmcVar.getMeasuredWidth() - (mmcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((mmcVar.getMeasuredHeight() - (mmcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            mmcVar.getViewTreeObserver().removeOnPreDrawListener(this);
            mmcVar.setTranslationX(measuredWidth);
            mmcVar.setTranslationY(measuredHeight);
            mmcVar.setScaleX(0.23f);
            mmcVar.setScaleY(0.23f);
            mmcVar.animate().setListener(null).cancel();
            mmcVar.animate().setListener(new epb(this, (byte) 18)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(t43.f).start();
            return false;
        }
        mmcVar.N = false;
        mmcVar.requestLayout();
        return false;
    }
}
