package defpackage;

import android.animation.ValueAnimator;
public final class g7d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h7d b;

    public g7d(h7d h7dVar, byte b) {
        this.a = b;
        this.b = h7dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h7d h7dVar = this.b;
        switch (b) {
            case 0:
                h7dVar.getClass();
                h7dVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7dVar.a(h7dVar.V, h7dVar.W);
                return;
            default:
                h7dVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7dVar.invalidate();
                return;
        }
    }
}
