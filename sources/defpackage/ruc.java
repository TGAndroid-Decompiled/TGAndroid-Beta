package defpackage;

import android.animation.ValueAnimator;
public final class ruc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final suc b;

    public ruc(suc sucVar, byte b) {
        this.a = b;
        this.b = sucVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        suc sucVar = this.b;
        switch (b) {
            case 0:
                sucVar.getClass();
                sucVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sucVar.a(sucVar.S, sucVar.T);
                return;
            default:
                sucVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sucVar.invalidate();
                return;
        }
    }
}
