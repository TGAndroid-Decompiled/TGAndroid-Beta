package defpackage;

import android.animation.ValueAnimator;
public final class qi1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final nu7 c;

    public qi1(nu7 nu7Var, byte b) {
        this.a = b;
        this.c = nu7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                fj1 fj1Var = (fj1) nu7Var;
                fj1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fj1Var.n0.invalidate();
                if (!this.b && fj1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                sb8 sb8Var = (sb8) nu7Var;
                sb8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sb8Var.Y.invalidate();
                if (!this.b && sb8Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                bkb bkbVar = (bkb) nu7Var;
                bkbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ljb ljbVar = bkbVar.E2;
                if (ljbVar != null) {
                    ljbVar.invalidate();
                }
                if (!this.b && bkbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                zyb zybVar = (zyb) nu7Var;
                zybVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zybVar.j2.invalidate();
                if (!this.b && zybVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
