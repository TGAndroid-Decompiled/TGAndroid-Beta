package defpackage;

import android.animation.ValueAnimator;
public final class sve implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uve b;

    public sve(uve uveVar, byte b) {
        this.a = b;
        this.b = uveVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uve uveVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uveVar.a.setStyleMorphProgress(floatValue);
                uveVar.x = floatValue;
                uveVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uveVar.s = floatValue2;
                uveVar.x = floatValue2;
                uveVar.requestLayout();
                uveVar.invalidate();
                return;
        }
    }
}
