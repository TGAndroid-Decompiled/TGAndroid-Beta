package defpackage;

import android.animation.ValueAnimator;
public final class b8a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v9a b;
    public final boolean c;

    public b8a(v9a v9aVar, boolean z, byte b) {
        this.a = b;
        this.b = v9aVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        v9a v9aVar = this.b;
        switch (b) {
            case 0:
                t8a t8aVar = v9aVar.l0;
                j8a j8aVar = v9aVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                t8aVar.setAlpha(f);
                t8aVar.setTranslationY(nm.M(8.0f) * floatValue);
                j8aVar.setAlpha(floatValue);
                j8aVar.setTranslationY(nm.M(8.0f) * f);
                v9aVar.n0.setAlpha(j8aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                v9aVar.n0.setAlpha(v9aVar.m0.getAlpha() * floatValue2);
                return;
        }
    }
}
