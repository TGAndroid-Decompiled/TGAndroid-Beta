package defpackage;

import android.animation.ValueAnimator;
public final class fi1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final ss7 c;

    public fi1(ss7 ss7Var, byte b) {
        this.a = b;
        this.c = ss7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                ti1 ti1Var = (ti1) ss7Var;
                ti1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ti1Var.q0.invalidate();
                if (!this.b && ti1Var.r0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                w98 w98Var = (w98) ss7Var;
                w98Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w98Var.b0.invalidate();
                if (!this.b && w98Var.c0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                neb nebVar = (neb) ss7Var;
                nebVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ydb ydbVar = nebVar.H2;
                if (ydbVar != null) {
                    ydbVar.invalidate();
                }
                if (!this.b && nebVar.I2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                kxe kxeVar = (kxe) ss7Var;
                kxeVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kxeVar.m2.invalidate();
                if (!this.b && kxeVar.n2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
