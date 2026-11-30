package defpackage;

import android.animation.ValueAnimator;
public final class npc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ppc b;

    public npc(ppc ppcVar, byte b) {
        this.a = b;
        this.b = ppcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ppc ppcVar = this.b;
        switch (b) {
            case 0:
                ppcVar.getClass();
                ppcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ppcVar.invalidate();
                ppcVar.U.c();
                return;
            case 1:
                ppcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ppcVar.invalidate();
                ppcVar.U.c();
                return;
            case 2:
                ppcVar.getClass();
                ppcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ppcVar.invalidate();
                ppcVar.U.c();
                return;
            case 3:
                ppcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ppcVar.invalidate();
                return;
            case 4:
                ppcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ppcVar.invalidate();
                return;
            default:
                ppcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ppcVar.invalidate();
                return;
        }
    }
}
