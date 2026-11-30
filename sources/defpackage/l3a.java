package defpackage;

import android.animation.ValueAnimator;
public final class l3a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f5a b;
    public final boolean c;

    public l3a(f5a f5aVar, boolean z, byte b) {
        this.a = b;
        this.b = f5aVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        f5a f5aVar = this.b;
        switch (b) {
            case 0:
                c4a c4aVar = f5aVar.i0;
                s3a s3aVar = f5aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                c4aVar.setAlpha(f);
                c4aVar.setTranslationY(hl.M(8.0f) * floatValue);
                s3aVar.setAlpha(floatValue);
                s3aVar.setTranslationY(hl.M(8.0f) * f);
                f5aVar.k0.setAlpha(s3aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                f5aVar.k0.setAlpha(f5aVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
