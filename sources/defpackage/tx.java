package defpackage;

import android.animation.ValueAnimator;
public final class tx implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wx b;

    public tx(wx wxVar, byte b) {
        this.a = b;
        this.b = wxVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wx wxVar = this.b;
        switch (b) {
            case 0:
                wxVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wxVar.c.invalidate();
                wxVar.u();
                wxVar.r();
                return;
            case 1:
                wxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wxVar.A();
                wxVar.u();
                wxVar.r();
                return;
            default:
                wxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!wxVar.n) {
                    wxVar.A();
                }
                wxVar.u();
                wxVar.r();
                return;
        }
    }
}
