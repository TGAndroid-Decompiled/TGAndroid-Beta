package defpackage;

import android.animation.ValueAnimator;
public final class k4a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e6a b;
    public final boolean c;

    public k4a(e6a e6aVar, boolean z, byte b) {
        this.a = b;
        this.b = e6aVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        e6a e6aVar = this.b;
        switch (b) {
            case 0:
                b5a b5aVar = e6aVar.i0;
                r4a r4aVar = e6aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                b5aVar.setAlpha(f);
                b5aVar.setTranslationY(gl.M(8.0f) * floatValue);
                r4aVar.setAlpha(floatValue);
                r4aVar.setTranslationY(gl.M(8.0f) * f);
                e6aVar.k0.setAlpha(r4aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                e6aVar.k0.setAlpha(e6aVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
