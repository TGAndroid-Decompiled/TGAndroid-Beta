package defpackage;

import android.animation.ValueAnimator;
public final class i1c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k1c b;

    public i1c(k1c k1cVar, byte b) {
        this.a = b;
        this.b = k1cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k1c k1cVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k1cVar.a.setStyleMorphProgress(floatValue);
                k1cVar.x = floatValue;
                k1cVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k1cVar.s = floatValue2;
                k1cVar.x = floatValue2;
                k1cVar.requestLayout();
                k1cVar.invalidate();
                return;
        }
    }
}
