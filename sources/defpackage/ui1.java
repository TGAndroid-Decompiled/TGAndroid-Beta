package defpackage;

import android.animation.ValueAnimator;
public final class ui1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final uv7 c;

    public ui1(uv7 uv7Var, byte b) {
        this.a = b;
        this.c = uv7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                jj1 jj1Var = (jj1) uv7Var;
                jj1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jj1Var.q0.invalidate();
                if (!this.b && jj1Var.r0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                uc8 uc8Var = (uc8) uv7Var;
                uc8Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uc8Var.b0.invalidate();
                if (!this.b && uc8Var.c0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                xjb xjbVar = (xjb) uv7Var;
                xjbVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hjb hjbVar = xjbVar.H2;
                if (hjbVar != null) {
                    hjbVar.invalidate();
                }
                if (!this.b && xjbVar.I2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                ple pleVar = (ple) uv7Var;
                pleVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pleVar.m2.invalidate();
                if (!this.b && pleVar.n2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
