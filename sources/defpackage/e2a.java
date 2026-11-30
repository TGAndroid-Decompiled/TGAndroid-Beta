package defpackage;

import android.animation.ValueAnimator;
public final class e2a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y3a b;
    public final boolean c;

    public e2a(y3a y3aVar, boolean z, byte b) {
        this.a = b;
        this.b = y3aVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        y3a y3aVar = this.b;
        switch (b) {
            case 0:
                v2a v2aVar = y3aVar.i0;
                l2a l2aVar = y3aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                v2aVar.setAlpha(f);
                v2aVar.setTranslationY(gl.M(8.0f) * floatValue);
                l2aVar.setAlpha(floatValue);
                l2aVar.setTranslationY(gl.M(8.0f) * f);
                y3aVar.k0.setAlpha(l2aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                y3aVar.k0.setAlpha(y3aVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
