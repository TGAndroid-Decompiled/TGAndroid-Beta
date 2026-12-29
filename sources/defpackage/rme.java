package defpackage;

import android.animation.ValueAnimator;
public final class rme implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tme b;

    public rme(tme tmeVar, byte b) {
        this.a = b;
        this.b = tmeVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tme tmeVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tmeVar.a.setStyleMorphProgress(floatValue);
                tmeVar.x = floatValue;
                tmeVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tmeVar.s = floatValue2;
                tmeVar.x = floatValue2;
                tmeVar.requestLayout();
                tmeVar.invalidate();
                return;
        }
    }
}
