package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class guc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final iuc c;

    public guc(iuc iucVar, float f, float f2) {
        this.c = iucVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        iuc iucVar = this.c;
        if (!iucVar.Q) {
            ValueAnimator valueAnimator = iucVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(iucVar.K, 0.0f);
            iucVar.e0 = ofFloat;
            ofFloat.addUpdateListener(iucVar.f0);
            iucVar.e0.setDuration(300L);
            iucVar.e0.start();
            float measuredWidth = this.a - ((iucVar.getMeasuredWidth() - (iucVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((iucVar.getMeasuredHeight() - (iucVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            iucVar.getViewTreeObserver().removeOnPreDrawListener(this);
            iucVar.setTranslationX(measuredWidth);
            iucVar.setTranslationY(measuredHeight);
            iucVar.setScaleX(0.23f);
            iucVar.setScaleY(0.23f);
            iucVar.animate().setListener(null).cancel();
            iucVar.animate().setListener(new kcb(this, (byte) 27)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(f73.f).start();
            return false;
        }
        iucVar.N = false;
        iucVar.requestLayout();
        return false;
    }
}
