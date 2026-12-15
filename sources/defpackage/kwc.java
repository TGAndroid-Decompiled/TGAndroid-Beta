package defpackage;

import android.animation.ValueAnimator;
public final class kwc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lwc b;

    public kwc(lwc lwcVar, byte b) {
        this.a = b;
        this.b = lwcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lwc lwcVar = this.b;
        switch (b) {
            case 0:
                lwcVar.getClass();
                lwcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwcVar.a(lwcVar.S, lwcVar.T);
                return;
            default:
                lwcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwcVar.invalidate();
                return;
        }
    }
}
