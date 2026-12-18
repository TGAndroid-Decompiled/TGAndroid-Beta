package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class o4d implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final q4d c;

    public o4d(q4d q4dVar, float f, float f2) {
        this.c = q4dVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        q4d q4dVar = this.c;
        if (!q4dVar.T) {
            ValueAnimator valueAnimator = q4dVar.h0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(q4dVar.N, 0.0f);
            q4dVar.h0 = ofFloat;
            ofFloat.addUpdateListener(q4dVar.i0);
            q4dVar.h0.setDuration(300L);
            q4dVar.h0.start();
            float measuredWidth = this.a - ((q4dVar.getMeasuredWidth() - (q4dVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((q4dVar.getMeasuredHeight() - (q4dVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            q4dVar.getViewTreeObserver().removeOnPreDrawListener(this);
            q4dVar.setTranslationX(measuredWidth);
            q4dVar.setTranslationY(measuredHeight);
            q4dVar.setScaleX(0.23f);
            q4dVar.setScaleY(0.23f);
            q4dVar.animate().setListener(null).cancel();
            q4dVar.animate().setListener(new ckb(this, (byte) 27)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(i83.f).start();
            return false;
        }
        q4dVar.Q = false;
        q4dVar.requestLayout();
        return false;
    }
}
