package defpackage;

import android.animation.ValueAnimator;
public final class a4a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d4a b;

    public a4a(d4a d4aVar, byte b) {
        this.a = b;
        this.b = d4aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d4a d4aVar = this.b;
        switch (b) {
            case 0:
                d4aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d4aVar.g();
                return;
            default:
                d4aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d4aVar.g();
                return;
        }
    }
}
