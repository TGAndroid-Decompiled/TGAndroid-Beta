package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class apc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final cpc c;

    public apc(cpc cpcVar, float f, float f2) {
        this.c = cpcVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        cpc cpcVar = this.c;
        if (!cpcVar.Q) {
            ValueAnimator valueAnimator = cpcVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(cpcVar.K, 0.0f);
            cpcVar.e0 = ofFloat;
            ofFloat.addUpdateListener(cpcVar.f0);
            cpcVar.e0.setDuration(300L);
            cpcVar.e0.start();
            float measuredWidth = this.a - ((cpcVar.getMeasuredWidth() - (cpcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((cpcVar.getMeasuredHeight() - (cpcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            cpcVar.getViewTreeObserver().removeOnPreDrawListener(this);
            cpcVar.setTranslationX(measuredWidth);
            cpcVar.setTranslationY(measuredHeight);
            cpcVar.setScaleX(0.23f);
            cpcVar.setScaleY(0.23f);
            cpcVar.animate().setListener(null).cancel();
            cpcVar.animate().setListener(new reb(this, (byte) 20)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(q53.f).start();
            return false;
        }
        cpcVar.N = false;
        cpcVar.requestLayout();
        return false;
    }
}
