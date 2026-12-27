package defpackage;

import android.animation.ValueAnimator;
public final class t3a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final w3a b;

    public t3a(w3a w3aVar, byte b) {
        this.a = b;
        this.b = w3aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w3a w3aVar = this.b;
        switch (b) {
            case 0:
                w3aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w3aVar.g();
                return;
            default:
                w3aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w3aVar.g();
                return;
        }
    }
}
