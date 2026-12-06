package defpackage;

import android.animation.ValueAnimator;
public final class gub implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hub b;

    public gub(hub hubVar, byte b) {
        this.a = b;
        this.b = hubVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hub hubVar = this.b;
        switch (b) {
            case 0:
                hubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hubVar.invalidate();
                return;
            case 1:
                hubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hubVar.invalidate();
                return;
            case 2:
                hubVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hubVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hubVar.s = floatValue;
                hubVar.x = (int) ((hubVar.h * floatValue) + 0.0f);
                hubVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hubVar.w = floatValue2;
                int i = hubVar.r;
                hubVar.y = i + ((int) Math.ceil((hubVar.n - i) * floatValue2));
                hubVar.invalidate();
                return;
        }
    }
}
