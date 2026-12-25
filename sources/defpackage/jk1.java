package defpackage;

import android.animation.ValueAnimator;
public final class jk1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final r28 c;

    public jk1(r28 r28Var, byte b) {
        this.a = b;
        this.c = r28Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                yk1 yk1Var = (yk1) r28Var;
                yk1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk1Var.q0.invalidate();
                if (!this.b && yk1Var.r0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                ck8 ck8Var = (ck8) r28Var;
                ck8Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ck8Var.b0.invalidate();
                if (!this.b && ck8Var.c0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                uub uubVar = (uub) r28Var;
                uubVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eub eubVar = uubVar.H2;
                if (eubVar != null) {
                    eubVar.invalidate();
                }
                if (!this.b && uubVar.I2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                y9c y9cVar = (y9c) r28Var;
                y9cVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y9cVar.m2.invalidate();
                if (!this.b && y9cVar.n2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
