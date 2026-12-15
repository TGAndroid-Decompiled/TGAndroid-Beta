package defpackage;

import android.animation.ValueAnimator;
public final class ti1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final qv7 c;

    public ti1(qv7 qv7Var, byte b) {
        this.a = b;
        this.c = qv7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                ij1 ij1Var = (ij1) qv7Var;
                ij1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij1Var.n0.invalidate();
                if (!this.b && ij1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                ad8 ad8Var = (ad8) qv7Var;
                ad8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ad8Var.Y.invalidate();
                if (!this.b && ad8Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                zlb zlbVar = (zlb) qv7Var;
                zlbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jlb jlbVar = zlbVar.E2;
                if (jlbVar != null) {
                    jlbVar.invalidate();
                }
                if (!this.b && zlbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                a1c a1cVar = (a1c) qv7Var;
                a1cVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a1cVar.j2.invalidate();
                if (!this.b && a1cVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
