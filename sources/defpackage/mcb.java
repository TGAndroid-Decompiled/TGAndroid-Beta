package defpackage;

import android.animation.ValueAnimator;
public final class mcb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pcb b;

    public mcb(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pcbVar.invalidate();
                return;
            case 1:
                pcbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                pcbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pcbVar.invalidate();
                return;
        }
    }
}
