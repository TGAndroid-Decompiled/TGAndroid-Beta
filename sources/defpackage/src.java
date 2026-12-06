package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class src implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final urc c;

    public src(urc urcVar, float f, float f2) {
        this.c = urcVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        urc urcVar = this.c;
        if (!urcVar.Q) {
            ValueAnimator valueAnimator = urcVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(urcVar.K, 0.0f);
            urcVar.e0 = ofFloat;
            ofFloat.addUpdateListener(urcVar.f0);
            urcVar.e0.setDuration(300L);
            urcVar.e0.start();
            float measuredWidth = this.a - ((urcVar.getMeasuredWidth() - (urcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((urcVar.getMeasuredHeight() - (urcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            urcVar.getViewTreeObserver().removeOnPreDrawListener(this);
            urcVar.setTranslationX(measuredWidth);
            urcVar.setTranslationY(measuredHeight);
            urcVar.setScaleX(0.23f);
            urcVar.setScaleY(0.23f);
            urcVar.animate().setListener(null).cancel();
            urcVar.animate().setListener(new tcb(this, (byte) 24)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(n63.f).start();
            return false;
        }
        urcVar.N = false;
        urcVar.requestLayout();
        return false;
    }
}
