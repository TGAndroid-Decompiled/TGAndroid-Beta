package defpackage;

import android.animation.ValueAnimator;
public final class rrc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final src b;

    public rrc(src srcVar, byte b) {
        this.a = b;
        this.b = srcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        src srcVar = this.b;
        switch (b) {
            case 0:
                srcVar.getClass();
                srcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srcVar.a(srcVar.S, srcVar.T);
                return;
            default:
                srcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srcVar.invalidate();
                return;
        }
    }
}
