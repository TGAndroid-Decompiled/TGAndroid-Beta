package defpackage;

import android.animation.ValueAnimator;
public final class ti1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final ov7 c;

    public ti1(ov7 ov7Var, byte b) {
        this.a = b;
        this.c = ov7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                ij1 ij1Var = (ij1) ov7Var;
                ij1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij1Var.n0.invalidate();
                if (!this.b && ij1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                yc8 yc8Var = (yc8) ov7Var;
                yc8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yc8Var.Y.invalidate();
                if (!this.b && yc8Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                xlb xlbVar = (xlb) ov7Var;
                xlbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hlb hlbVar = xlbVar.E2;
                if (hlbVar != null) {
                    hlbVar.invalidate();
                }
                if (!this.b && xlbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                y0c y0cVar = (y0c) ov7Var;
                y0cVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y0cVar.j2.invalidate();
                if (!this.b && y0cVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
