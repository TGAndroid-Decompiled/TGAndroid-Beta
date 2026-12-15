package defpackage;

import android.animation.ValueAnimator;
public final class oyb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qyb b;

    public oyb(qyb qybVar, byte b) {
        this.a = b;
        this.b = qybVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qyb qybVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qybVar.a.setStyleMorphProgress(floatValue);
                qybVar.x = floatValue;
                qybVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qybVar.s = floatValue2;
                qybVar.x = floatValue2;
                qybVar.requestLayout();
                qybVar.invalidate();
                return;
        }
    }
}
