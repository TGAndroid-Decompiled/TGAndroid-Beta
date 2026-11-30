package defpackage;

import android.animation.ValueAnimator;
public final class jh1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final ap7 c;

    public jh1(ap7 ap7Var, byte b) {
        this.a = b;
        this.c = ap7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                yh1 yh1Var = (yh1) ap7Var;
                yh1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh1Var.n0.invalidate();
                if (!this.b && yh1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                g68 g68Var = (g68) ap7Var;
                g68Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g68Var.Y.invalidate();
                if (!this.b && g68Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                jeb jebVar = (jeb) ap7Var;
                jebVar.E2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tdb tdbVar = jebVar.D2;
                if (tdbVar != null) {
                    tdbVar.invalidate();
                }
                if (!this.b && jebVar.E2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                ftb ftbVar = (ftb) ap7Var;
                ftbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ftbVar.j2.invalidate();
                if (!this.b && ftbVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
