package defpackage;

import android.animation.ValueAnimator;
public final class bmc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dmc b;

    public bmc(dmc dmcVar, byte b) {
        this.a = b;
        this.b = dmcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dmc dmcVar = this.b;
        switch (b) {
            case 0:
                dd ddVar = dmcVar.f;
                ddVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.invalidate();
                return;
            default:
                dmcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dmcVar.h();
                return;
        }
    }
}
