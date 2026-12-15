package defpackage;

import android.animation.ValueAnimator;
public final class ti1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final kv7 c;

    public ti1(kv7 kv7Var, byte b) {
        this.a = b;
        this.c = kv7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                ij1 ij1Var = (ij1) kv7Var;
                ij1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij1Var.n0.invalidate();
                if (!this.b && ij1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                uc8 uc8Var = (uc8) kv7Var;
                uc8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uc8Var.Y.invalidate();
                if (!this.b && uc8Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                nlb nlbVar = (nlb) kv7Var;
                nlbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xkb xkbVar = nlbVar.E2;
                if (xkbVar != null) {
                    xkbVar.invalidate();
                }
                if (!this.b && nlbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                p0c p0cVar = (p0c) kv7Var;
                p0cVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p0cVar.j2.invalidate();
                if (!this.b && p0cVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
