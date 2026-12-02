package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class vpc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final xpc c;

    public vpc(xpc xpcVar, float f, float f2) {
        this.c = xpcVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        xpc xpcVar = this.c;
        if (!xpcVar.Q) {
            ValueAnimator valueAnimator = xpcVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(xpcVar.K, 0.0f);
            xpcVar.e0 = ofFloat;
            ofFloat.addUpdateListener(xpcVar.f0);
            xpcVar.e0.setDuration(300L);
            xpcVar.e0.start();
            float measuredWidth = this.a - ((xpcVar.getMeasuredWidth() - (xpcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((xpcVar.getMeasuredHeight() - (xpcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            xpcVar.getViewTreeObserver().removeOnPreDrawListener(this);
            xpcVar.setTranslationX(measuredWidth);
            xpcVar.setTranslationY(measuredHeight);
            xpcVar.setScaleX(0.23f);
            xpcVar.setScaleY(0.23f);
            xpcVar.animate().setListener(null).cancel();
            xpcVar.animate().setListener(new kfb(this, (byte) 20)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(j63.f).start();
            return false;
        }
        xpcVar.N = false;
        xpcVar.requestLayout();
        return false;
    }
}
