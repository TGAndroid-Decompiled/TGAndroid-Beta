package defpackage;

import android.animation.ValueAnimator;
public final class k2a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n2a b;

    public k2a(n2a n2aVar, byte b) {
        this.a = b;
        this.b = n2aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n2a n2aVar = this.b;
        switch (b) {
            case 0:
                n2aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n2aVar.g();
                return;
            default:
                n2aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n2aVar.g();
                return;
        }
    }
}
