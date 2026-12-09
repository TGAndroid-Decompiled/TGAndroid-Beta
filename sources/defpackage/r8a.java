package defpackage;

import android.animation.ValueAnimator;
public final class r8a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u8a b;

    public r8a(u8a u8aVar, byte b) {
        this.a = b;
        this.b = u8aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u8a u8aVar = this.b;
        switch (b) {
            case 0:
                u8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u8aVar.W.i0.invalidate();
                return;
            case 1:
                u8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u8aVar.W.i0.invalidate();
                return;
            default:
                u8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u8aVar.W.i0.invalidate();
                return;
        }
    }
}
