package defpackage;

import android.animation.ValueAnimator;
public final class o8a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jaa b;
    public final boolean c;

    public o8a(jaa jaaVar, boolean z, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                f9a f9aVar = jaaVar.i0;
                v8a v8aVar = jaaVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                f9aVar.setAlpha(f);
                f9aVar.setTranslationY(bm.M(8.0f) * floatValue);
                v8aVar.setAlpha(floatValue);
                v8aVar.setTranslationY(bm.M(8.0f) * f);
                jaaVar.k0.setAlpha(v8aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                jaaVar.k0.setAlpha(jaaVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
