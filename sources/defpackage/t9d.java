package defpackage;

import android.animation.ValueAnimator;
public final class t9d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u9d b;

    public t9d(u9d u9dVar, byte b) {
        this.a = b;
        this.b = u9dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u9d u9dVar = this.b;
        switch (b) {
            case 0:
                u9dVar.getClass();
                u9dVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9dVar.a(u9dVar.V, u9dVar.W);
                return;
            default:
                u9dVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9dVar.invalidate();
                return;
        }
    }
}
