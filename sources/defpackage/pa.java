package defpackage;

import android.animation.ValueAnimator;
public final class pa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qa b;
    public final x53 c;

    public pa(qa qaVar, x53 x53Var, byte b) {
        this.a = b;
        this.b = qaVar;
        this.c = x53Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x53 x53Var = this.c;
        qa qaVar = this.b;
        switch (b) {
            case 0:
                qaVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                x53Var.invalidate();
                return;
            default:
                qaVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                x53Var.invalidate();
                return;
        }
    }
}
