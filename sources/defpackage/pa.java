package defpackage;

import android.animation.ValueAnimator;
public final class pa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qa b;
    public final l73 c;

    public pa(qa qaVar, l73 l73Var, byte b) {
        this.a = b;
        this.b = qaVar;
        this.c = l73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l73 l73Var = this.c;
        qa qaVar = this.b;
        switch (b) {
            case 0:
                qaVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                l73Var.invalidate();
                return;
            default:
                qaVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                l73Var.invalidate();
                return;
        }
    }
}
