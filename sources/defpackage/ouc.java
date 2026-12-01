package defpackage;

import android.animation.ValueAnimator;
public final class ouc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dwc b;

    public ouc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                dwcVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                dwcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dwcVar.b1();
                return;
        }
    }
}
