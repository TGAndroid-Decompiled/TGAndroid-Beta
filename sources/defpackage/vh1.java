package defpackage;

import android.animation.ValueAnimator;
public final class vh1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final kr7 c;

    public vh1(kr7 kr7Var, byte b) {
        this.a = b;
        this.c = kr7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                ki1 ki1Var = (ki1) kr7Var;
                ki1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki1Var.n0.invalidate();
                if (!this.b && ki1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                r88 r88Var = (r88) kr7Var;
                r88Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r88Var.Y.invalidate();
                if (!this.b && r88Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                vgb vgbVar = (vgb) kr7Var;
                vgbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fgb fgbVar = vgbVar.E2;
                if (fgbVar != null) {
                    fgbVar.invalidate();
                }
                if (!this.b && vgbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                uvb uvbVar = (uvb) kr7Var;
                uvbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uvbVar.j2.invalidate();
                if (!this.b && uvbVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
