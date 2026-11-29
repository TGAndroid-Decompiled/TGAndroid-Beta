package defpackage;

import android.animation.ValueAnimator;
public final class ncb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pcb b;

    public ncb(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.b(valueAnimator);
                return;
            default:
                pcbVar.getClass();
                pcbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
