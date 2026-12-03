package defpackage;

import android.animation.ValueAnimator;
public final class d5a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x6a b;
    public final boolean c;

    public d5a(x6a x6aVar, boolean z, byte b) {
        this.a = b;
        this.b = x6aVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        x6a x6aVar = this.b;
        switch (b) {
            case 0:
                u5a u5aVar = x6aVar.i0;
                k5a k5aVar = x6aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                u5aVar.setAlpha(f);
                u5aVar.setTranslationY(ol.M(8.0f) * floatValue);
                k5aVar.setAlpha(floatValue);
                k5aVar.setTranslationY(ol.M(8.0f) * f);
                x6aVar.k0.setAlpha(k5aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                x6aVar.k0.setAlpha(x6aVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
