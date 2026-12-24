package defpackage;

import android.animation.ValueAnimator;
public final class fmc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hmc b;

    public fmc(hmc hmcVar, byte b) {
        this.a = b;
        this.b = hmcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hmc hmcVar = this.b;
        switch (b) {
            case 0:
                hmcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hmcVar.h();
                hmcVar.g();
                return;
            default:
                hmcVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                hmcVar.h.invalidate();
                return;
        }
    }
}
