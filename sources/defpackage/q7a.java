package defpackage;

import android.animation.ValueAnimator;
public final class q7a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m9a b;
    public final boolean c;

    public q7a(m9a m9aVar, boolean z, byte b) {
        this.a = b;
        this.b = m9aVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        m9a m9aVar = this.b;
        switch (b) {
            case 0:
                i8a i8aVar = m9aVar.i0;
                y7a y7aVar = m9aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                i8aVar.setAlpha(f);
                i8aVar.setTranslationY(bm.M(8.0f) * floatValue);
                y7aVar.setAlpha(floatValue);
                y7aVar.setTranslationY(bm.M(8.0f) * f);
                m9aVar.k0.setAlpha(y7aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                m9aVar.k0.setAlpha(m9aVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
