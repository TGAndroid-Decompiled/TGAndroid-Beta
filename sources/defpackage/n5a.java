package defpackage;

import android.animation.ValueAnimator;
public final class n5a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q5a b;

    public n5a(q5a q5aVar, byte b) {
        this.a = b;
        this.b = q5aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q5a q5aVar = this.b;
        switch (b) {
            case 0:
                q5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q5aVar.W.i0.invalidate();
                return;
            case 1:
                q5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q5aVar.W.i0.invalidate();
                return;
            default:
                q5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q5aVar.W.i0.invalidate();
                return;
        }
    }
}
