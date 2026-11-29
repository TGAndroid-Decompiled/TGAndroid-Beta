package defpackage;

import android.animation.ValueAnimator;
public final class pa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qa b;
    public final t63 c;

    public pa(qa qaVar, t63 t63Var, byte b) {
        this.a = b;
        this.b = qaVar;
        this.c = t63Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t63 t63Var = this.c;
        qa qaVar = this.b;
        switch (b) {
            case 0:
                qaVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                t63Var.invalidate();
                return;
            default:
                qaVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                t63Var.invalidate();
                return;
        }
    }
}
