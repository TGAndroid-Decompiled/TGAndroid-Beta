package defpackage;

import android.animation.ValueAnimator;
public final class nj1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final r18 c;

    public nj1(r18 r18Var, byte b) {
        this.a = b;
        this.c = r18Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                ck1 ck1Var = (ck1) r18Var;
                ck1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ck1Var.q0.invalidate();
                if (!this.b && ck1Var.r0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                qj8 qj8Var = (qj8) r18Var;
                qj8Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj8Var.b0.invalidate();
                if (!this.b && qj8Var.c0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                qtb qtbVar = (qtb) r18Var;
                qtbVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                btb btbVar = qtbVar.H2;
                if (btbVar != null) {
                    btbVar.invalidate();
                }
                if (!this.b && qtbVar.I2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                f9c f9cVar = (f9c) r18Var;
                f9cVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9cVar.m2.invalidate();
                if (!this.b && f9cVar.n2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
