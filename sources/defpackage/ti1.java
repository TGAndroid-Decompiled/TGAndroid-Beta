package defpackage;

import android.animation.ValueAnimator;
public final class ti1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final nv7 c;

    public ti1(nv7 nv7Var, byte b) {
        this.a = b;
        this.c = nv7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                ij1 ij1Var = (ij1) nv7Var;
                ij1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij1Var.n0.invalidate();
                if (!this.b && ij1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                xc8 xc8Var = (xc8) nv7Var;
                xc8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc8Var.Y.invalidate();
                if (!this.b && xc8Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                ulb ulbVar = (ulb) nv7Var;
                ulbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                elb elbVar = ulbVar.E2;
                if (elbVar != null) {
                    elbVar.invalidate();
                }
                if (!this.b && ulbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                w0c w0cVar = (w0c) nv7Var;
                w0cVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w0cVar.j2.invalidate();
                if (!this.b && w0cVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
