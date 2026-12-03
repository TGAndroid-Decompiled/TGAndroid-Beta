package defpackage;

import android.animation.ValueAnimator;
public final class pa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qa b;
    public final m73 c;

    public pa(qa qaVar, m73 m73Var, byte b) {
        this.a = b;
        this.b = qaVar;
        this.c = m73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m73 m73Var = this.c;
        qa qaVar = this.b;
        switch (b) {
            case 0:
                qaVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                m73Var.invalidate();
                return;
            default:
                qaVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                m73Var.invalidate();
                return;
        }
    }
}
