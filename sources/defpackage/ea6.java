package defpackage;

import android.animation.ValueAnimator;
public final class ea6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ha6 b;
    public final ga6 c;

    public ea6(ha6 ha6Var, ga6 ga6Var, byte b) {
        this.a = b;
        this.b = ha6Var;
        this.c = ga6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ga6 ga6Var = this.c;
        ha6 ha6Var = this.b;
        switch (b) {
            case 0:
                ga6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ha6Var.invalidate();
                return;
            default:
                ha6Var.getClass();
                ga6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ha6Var.invalidate();
                return;
        }
    }
}
