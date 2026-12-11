package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class bsc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final dsc c;

    public bsc(dsc dscVar, float f, float f2) {
        this.c = dscVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        dsc dscVar = this.c;
        if (!dscVar.Q) {
            ValueAnimator valueAnimator = dscVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(dscVar.K, 0.0f);
            dscVar.e0 = ofFloat;
            ofFloat.addUpdateListener(dscVar.f0);
            dscVar.e0.setDuration(300L);
            dscVar.e0.start();
            float measuredWidth = this.a - ((dscVar.getMeasuredWidth() - (dscVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((dscVar.getMeasuredHeight() - (dscVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            dscVar.getViewTreeObserver().removeOnPreDrawListener(this);
            dscVar.setTranslationX(measuredWidth);
            dscVar.setTranslationY(measuredHeight);
            dscVar.setScaleX(0.23f);
            dscVar.setScaleY(0.23f);
            dscVar.animate().setListener(null).cancel();
            dscVar.animate().setListener(new ocb(this, (byte) 25)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(r63.f).start();
            return false;
        }
        dscVar.N = false;
        dscVar.requestLayout();
        return false;
    }
}
