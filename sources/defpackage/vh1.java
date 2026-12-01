package defpackage;

import android.animation.ValueAnimator;
public final class vh1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final jr7 c;

    public vh1(jr7 jr7Var, byte b) {
        this.a = b;
        this.c = jr7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                ki1 ki1Var = (ki1) jr7Var;
                ki1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki1Var.n0.invalidate();
                if (!this.b && ki1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                q88 q88Var = (q88) jr7Var;
                q88Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q88Var.Y.invalidate();
                if (!this.b && q88Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                ugb ugbVar = (ugb) jr7Var;
                ugbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                egb egbVar = ugbVar.E2;
                if (egbVar != null) {
                    egbVar.invalidate();
                }
                if (!this.b && ugbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                svb svbVar = (svb) jr7Var;
                svbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                svbVar.j2.invalidate();
                if (!this.b && svbVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
