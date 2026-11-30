package defpackage;

import android.animation.ValueAnimator;
public final class jh1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final hq7 c;

    public jh1(hq7 hq7Var, byte b) {
        this.a = b;
        this.c = hq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                yh1 yh1Var = (yh1) hq7Var;
                yh1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh1Var.n0.invalidate();
                if (!this.b && yh1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                n78 n78Var = (n78) hq7Var;
                n78Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n78Var.Y.invalidate();
                if (!this.b && n78Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                qfb qfbVar = (qfb) hq7Var;
                qfbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                afb afbVar = qfbVar.E2;
                if (afbVar != null) {
                    afbVar.invalidate();
                }
                if (!this.b && qfbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                nub nubVar = (nub) hq7Var;
                nubVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nubVar.j2.invalidate();
                if (!this.b && nubVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
