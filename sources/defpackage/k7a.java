package defpackage;

import android.animation.ValueAnimator;
public final class k7a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e9a b;
    public final boolean c;

    public k7a(e9a e9aVar, boolean z, byte b) {
        this.a = b;
        this.b = e9aVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        e9a e9aVar = this.b;
        switch (b) {
            case 0:
                b8a b8aVar = e9aVar.i0;
                r7a r7aVar = e9aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                b8aVar.setAlpha(f);
                b8aVar.setTranslationY(am.M(8.0f) * floatValue);
                r7aVar.setAlpha(floatValue);
                r7aVar.setTranslationY(am.M(8.0f) * f);
                e9aVar.k0.setAlpha(r7aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                e9aVar.k0.setAlpha(e9aVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
