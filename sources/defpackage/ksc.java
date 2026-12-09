package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class ksc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final msc c;

    public ksc(msc mscVar, float f, float f2) {
        this.c = mscVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        msc mscVar = this.c;
        if (!mscVar.Q) {
            ValueAnimator valueAnimator = mscVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(mscVar.K, 0.0f);
            mscVar.e0 = ofFloat;
            ofFloat.addUpdateListener(mscVar.f0);
            mscVar.e0.setDuration(300L);
            mscVar.e0.start();
            float measuredWidth = this.a - ((mscVar.getMeasuredWidth() - (mscVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((mscVar.getMeasuredHeight() - (mscVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            mscVar.getViewTreeObserver().removeOnPreDrawListener(this);
            mscVar.setTranslationX(measuredWidth);
            mscVar.setTranslationY(measuredHeight);
            mscVar.setScaleX(0.23f);
            mscVar.setScaleY(0.23f);
            mscVar.animate().setListener(null).cancel();
            mscVar.animate().setListener(new tcb(this, (byte) 26)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(t63.f).start();
            return false;
        }
        mscVar.N = false;
        mscVar.requestLayout();
        return false;
    }
}
