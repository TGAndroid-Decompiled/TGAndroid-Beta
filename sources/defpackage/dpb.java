package defpackage;

import android.animation.ValueAnimator;
public final class dpb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fpb b;

    public dpb(fpb fpbVar, byte b) {
        this.a = b;
        this.b = fpbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fpb fpbVar = this.b;
        switch (b) {
            case 0:
                fpbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpbVar.invalidate();
                return;
            case 1:
                fpbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpbVar.invalidate();
                return;
            case 2:
                fpbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpbVar.s = floatValue;
                fpbVar.x = (int) ((fpbVar.h * floatValue) + 0.0f);
                fpbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpbVar.w = floatValue2;
                int i = fpbVar.r;
                fpbVar.y = i + ((int) Math.ceil((fpbVar.n - i) * floatValue2));
                fpbVar.invalidate();
                return;
        }
    }
}
