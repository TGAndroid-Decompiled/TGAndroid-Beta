package defpackage;

import android.animation.ValueAnimator;
public final class fk1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final a38 c;

    public fk1(a38 a38Var, byte b) {
        this.a = b;
        this.c = a38Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                uk1 uk1Var = (uk1) a38Var;
                uk1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uk1Var.q0.invalidate();
                if (!this.b && uk1Var.r0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                yk8 yk8Var = (yk8) a38Var;
                yk8Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk8Var.b0.invalidate();
                if (!this.b && yk8Var.c0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                lvb lvbVar = (lvb) a38Var;
                lvbVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wub wubVar = lvbVar.H2;
                if (wubVar != null) {
                    wubVar.invalidate();
                }
                if (!this.b && lvbVar.I2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                jud judVar = (jud) a38Var;
                judVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                judVar.m2.invalidate();
                if (!this.b && judVar.n2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
