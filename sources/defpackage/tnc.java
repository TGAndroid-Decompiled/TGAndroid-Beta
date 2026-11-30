package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
public final class tnc implements ViewTreeObserver.OnPreDrawListener {
    public final float a;
    public final float b;
    public final vnc c;

    public tnc(vnc vncVar, float f, float f2) {
        this.c = vncVar;
        this.a = f;
        this.b = f2;
    }

    @Override
    public final boolean onPreDraw() {
        vnc vncVar = this.c;
        if (!vncVar.Q) {
            ValueAnimator valueAnimator = vncVar.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(vncVar.K, 0.0f);
            vncVar.e0 = ofFloat;
            ofFloat.addUpdateListener(vncVar.f0);
            vncVar.e0.setDuration(300L);
            vncVar.e0.start();
            float measuredWidth = this.a - ((vncVar.getMeasuredWidth() - (vncVar.getMeasuredWidth() * 0.23f)) / 2.0f);
            float measuredHeight = this.b - ((vncVar.getMeasuredHeight() - (vncVar.getMeasuredHeight() * 0.23f)) / 2.0f);
            vncVar.getViewTreeObserver().removeOnPreDrawListener(this);
            vncVar.setTranslationX(measuredWidth);
            vncVar.setTranslationY(measuredHeight);
            vncVar.setScaleX(0.23f);
            vncVar.setScaleY(0.23f);
            vncVar.animate().setListener(null).cancel();
            vncVar.animate().setListener(new mqb(this, (byte) 18)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(v43.f).start();
            return false;
        }
        vncVar.N = false;
        vncVar.requestLayout();
        return false;
    }
}
