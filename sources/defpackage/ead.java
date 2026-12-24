package defpackage;

import android.animation.ValueAnimator;
public final class ead implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gad b;

    public ead(gad gadVar, byte b) {
        this.a = b;
        this.b = gadVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gad gadVar = this.b;
        switch (b) {
            case 0:
                gadVar.getClass();
                gadVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gadVar.invalidate();
                gadVar.a0.c();
                return;
            case 1:
                gadVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gadVar.invalidate();
                gadVar.a0.c();
                return;
            case 2:
                gadVar.getClass();
                gadVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gadVar.invalidate();
                gadVar.a0.c();
                return;
            case 3:
                gadVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gadVar.invalidate();
                return;
            case 4:
                gadVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gadVar.invalidate();
                return;
            default:
                gadVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gadVar.invalidate();
                return;
        }
    }
}
