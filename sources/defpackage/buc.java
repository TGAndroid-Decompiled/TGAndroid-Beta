package defpackage;

import android.animation.ValueAnimator;
public final class buc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cuc b;

    public buc(cuc cucVar, byte b) {
        this.a = b;
        this.b = cucVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cuc cucVar = this.b;
        switch (b) {
            case 0:
                cucVar.getClass();
                cucVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cucVar.a(cucVar.S, cucVar.T);
                return;
            default:
                cucVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cucVar.invalidate();
                return;
        }
    }
}
