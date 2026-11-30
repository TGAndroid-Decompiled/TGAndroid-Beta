package defpackage;

import android.animation.ValueAnimator;
public final class uka implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tla b;
    public final yma c;

    public uka(yma ymaVar, tla tlaVar, byte b) {
        this.a = b;
        this.c = ymaVar;
        this.b = tlaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tla tlaVar = this.b;
        yma ymaVar = this.c;
        switch (b) {
            case 0:
                ymaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tlaVar.h.invalidate();
                return;
            default:
                ymaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tlaVar.h.invalidate();
                return;
        }
    }
}
