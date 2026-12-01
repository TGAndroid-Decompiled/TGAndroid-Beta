package defpackage;

import android.animation.ValueAnimator;
public final class vh1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final gr7 c;

    public vh1(gr7 gr7Var, byte b) {
        this.a = b;
        this.c = gr7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gr7 gr7Var = this.c;
        switch (b) {
            case 0:
                ki1 ki1Var = (ki1) gr7Var;
                ki1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki1Var.n0.invalidate();
                if (!this.b && ki1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                n88 n88Var = (n88) gr7Var;
                n88Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n88Var.Y.invalidate();
                if (!this.b && n88Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                rgb rgbVar = (rgb) gr7Var;
                rgbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bgb bgbVar = rgbVar.E2;
                if (bgbVar != null) {
                    bgbVar.invalidate();
                }
                if (!this.b && rgbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                pvb pvbVar = (pvb) gr7Var;
                pvbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pvbVar.j2.invalidate();
                if (!this.b && pvbVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
