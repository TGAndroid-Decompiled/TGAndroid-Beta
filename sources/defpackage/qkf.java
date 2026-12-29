package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class qkf implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final skf c;

    public qkf(skf skfVar, float f, float f2) {
        this.c = skfVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        skf skfVar = this.c;
        if (!skfVar.T) {
            ValueAnimator valueAnimator = skfVar.h0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(skfVar.N, 0.0f);
            skfVar.h0 = ofFloat;
            ofFloat.addUpdateListener(skfVar.i0);
            skfVar.h0.setDuration(300L);
            skfVar.h0.start();
            float measuredWidth = this.a - ((skfVar.getMeasuredWidth() - (skfVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((skfVar.getMeasuredHeight() - (skfVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            skfVar.getViewTreeObserver().removeOnPreDrawListener(this);
            skfVar.setTranslationX(measuredWidth);
            skfVar.setTranslationY(measuredHeight);
            skfVar.setScaleX(0.23f);
            skfVar.setScaleY(0.23f);
            skfVar.animate().setListener(null).cancel();
            skfVar.animate().setListener(new fkf(this, (byte) 1)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(i63.f).start();
            return false;
        }
        skfVar.Q = false;
        skfVar.requestLayout();
        return false;
    }
}
