package defpackage;

import android.animation.ValueAnimator;
public final class n4a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h6a b;
    public final boolean c;

    public n4a(h6a h6aVar, boolean z, byte b) {
        this.a = b;
        this.b = h6aVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                e5a e5aVar = h6aVar.i0;
                u4a u4aVar = h6aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                e5aVar.setAlpha(f);
                e5aVar.setTranslationY(gl.M(8.0f) * floatValue);
                u4aVar.setAlpha(floatValue);
                u4aVar.setTranslationY(gl.M(8.0f) * f);
                h6aVar.k0.setAlpha(u4aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                h6aVar.k0.setAlpha(h6aVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
