package defpackage;

import android.animation.ValueAnimator;
public final class trb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final urb b;

    public trb(urb urbVar, byte b) {
        this.a = b;
        this.b = urbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        urb urbVar = this.b;
        switch (b) {
            case 0:
                urbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urbVar.invalidate();
                return;
            case 1:
                urbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urbVar.invalidate();
                return;
            case 2:
                urbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urbVar.s = floatValue;
                urbVar.x = (int) ((urbVar.h * floatValue) + 0.0f);
                urbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urbVar.w = floatValue2;
                int i = urbVar.r;
                urbVar.y = i + ((int) Math.ceil((urbVar.n - i) * floatValue2));
                urbVar.invalidate();
                return;
        }
    }
}
