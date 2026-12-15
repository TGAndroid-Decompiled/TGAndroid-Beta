package defpackage;

import android.animation.ValueAnimator;
public final class s8a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final naa b;
    public final boolean c;

    public s8a(naa naaVar, boolean z, byte b) {
        this.a = b;
        this.b = naaVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        naa naaVar = this.b;
        switch (b) {
            case 0:
                j9a j9aVar = naaVar.i0;
                z8a z8aVar = naaVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                j9aVar.setAlpha(f);
                j9aVar.setTranslationY(bm.M(8.0f) * floatValue);
                z8aVar.setAlpha(floatValue);
                z8aVar.setTranslationY(bm.M(8.0f) * f);
                naaVar.k0.setAlpha(z8aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                naaVar.k0.setAlpha(naaVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
