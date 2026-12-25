package defpackage;

import android.animation.ValueAnimator;
public final class h8d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i8d b;

    public h8d(i8d i8dVar, byte b) {
        this.a = b;
        this.b = i8dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i8d i8dVar = this.b;
        switch (b) {
            case 0:
                i8dVar.getClass();
                i8dVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8dVar.a(i8dVar.V, i8dVar.W);
                return;
            default:
                i8dVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8dVar.invalidate();
                return;
        }
    }
}
