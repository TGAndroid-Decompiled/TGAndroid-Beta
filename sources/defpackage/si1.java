package defpackage;

import android.animation.ValueAnimator;
public final class si1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final zu7 c;

    public si1(zu7 zu7Var, byte b) {
        this.a = b;
        this.c = zu7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                hj1 hj1Var = (hj1) zu7Var;
                hj1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hj1Var.n0.invalidate();
                if (!this.b && hj1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                bc8 bc8Var = (bc8) zu7Var;
                bc8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bc8Var.Y.invalidate();
                if (!this.b && bc8Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                gkb gkbVar = (gkb) zu7Var;
                gkbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qjb qjbVar = gkbVar.E2;
                if (qjbVar != null) {
                    qjbVar.invalidate();
                }
                if (!this.b && gkbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                dzb dzbVar = (dzb) zu7Var;
                dzbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dzbVar.j2.invalidate();
                if (!this.b && dzbVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
