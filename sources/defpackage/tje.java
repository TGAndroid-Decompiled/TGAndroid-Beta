package defpackage;

import android.animation.ValueAnimator;
public final class tje implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vje b;

    public tje(vje vjeVar, byte b) {
        this.a = b;
        this.b = vjeVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vje vjeVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vjeVar.a.setStyleMorphProgress(floatValue);
                vjeVar.x = floatValue;
                vjeVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vjeVar.s = floatValue2;
                vjeVar.x = floatValue2;
                vjeVar.requestLayout();
                vjeVar.invalidate();
                return;
        }
    }
}
