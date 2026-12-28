package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class sgf implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final ugf c;

    public sgf(ugf ugfVar, float f, float f2) {
        this.c = ugfVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        ugf ugfVar = this.c;
        if (!ugfVar.T) {
            ValueAnimator valueAnimator = ugfVar.h0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(ugfVar.N, 0.0f);
            ugfVar.h0 = ofFloat;
            ofFloat.addUpdateListener(ugfVar.i0);
            ugfVar.h0.setDuration(300L);
            ugfVar.h0.start();
            float measuredWidth = this.a - ((ugfVar.getMeasuredWidth() - (ugfVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((ugfVar.getMeasuredHeight() - (ugfVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            ugfVar.getViewTreeObserver().removeOnPreDrawListener(this);
            ugfVar.setTranslationX(measuredWidth);
            ugfVar.setTranslationY(measuredHeight);
            ugfVar.setScaleX(0.23f);
            ugfVar.setScaleY(0.23f);
            ugfVar.animate().setListener(null).cancel();
            ugfVar.animate().setListener(new igf(this, (byte) 1)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(h63.f).start();
            return false;
        }
        ugfVar.Q = false;
        ugfVar.requestLayout();
        return false;
    }
}
