package defpackage;

import android.animation.ValueAnimator;
public final class hsd implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jsd b;

    public hsd(jsd jsdVar, byte b) {
        this.a = b;
        this.b = jsdVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jsd jsdVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jsdVar.a.setStyleMorphProgress(floatValue);
                jsdVar.x = floatValue;
                jsdVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jsdVar.s = floatValue2;
                jsdVar.x = floatValue2;
                jsdVar.requestLayout();
                jsdVar.invalidate();
                return;
        }
    }
}
