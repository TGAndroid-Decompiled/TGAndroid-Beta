package defpackage;

import android.animation.ValueAnimator;
public final class oha implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rha b;

    public oha(rha rhaVar, byte b) {
        this.a = b;
        this.b = rhaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rha rhaVar = this.b;
        switch (b) {
            case 0:
                rhaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rhaVar.a0.l0.invalidate();
                return;
            case 1:
                rhaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rhaVar.a0.l0.invalidate();
                return;
            default:
                rhaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rhaVar.a0.l0.invalidate();
                return;
        }
    }
}
