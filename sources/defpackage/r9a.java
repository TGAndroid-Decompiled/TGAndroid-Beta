package defpackage;

import android.animation.ValueAnimator;
public final class r9a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u9a b;

    public r9a(u9a u9aVar, byte b) {
        this.a = b;
        this.b = u9aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u9a u9aVar = this.b;
        switch (b) {
            case 0:
                u9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9aVar.W.i0.invalidate();
                return;
            case 1:
                u9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9aVar.W.i0.invalidate();
                return;
            default:
                u9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9aVar.W.i0.invalidate();
                return;
        }
    }
}
