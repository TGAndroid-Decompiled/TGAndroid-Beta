package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class krc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final mrc c;

    public krc(mrc mrcVar, float f, float f2) {
        this.c = mrcVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        mrc mrcVar = this.c;
        if (!mrcVar.Q) {
            ValueAnimator valueAnimator = mrcVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(mrcVar.K, 0.0f);
            mrcVar.e0 = ofFloat;
            ofFloat.addUpdateListener(mrcVar.f0);
            mrcVar.e0.setDuration(300L);
            mrcVar.e0.start();
            float measuredWidth = this.a - ((mrcVar.getMeasuredWidth() - (mrcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((mrcVar.getMeasuredHeight() - (mrcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            mrcVar.getViewTreeObserver().removeOnPreDrawListener(this);
            mrcVar.setTranslationX(measuredWidth);
            mrcVar.setTranslationY(measuredHeight);
            mrcVar.setScaleX(0.23f);
            mrcVar.setScaleY(0.23f);
            mrcVar.animate().setListener(null).cancel();
            mrcVar.animate().setListener(new kcb(this, (byte) 24)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(j63.f).start();
            return false;
        }
        mrcVar.N = false;
        mrcVar.requestLayout();
        return false;
    }
}
