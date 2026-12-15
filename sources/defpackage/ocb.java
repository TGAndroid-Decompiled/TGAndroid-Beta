package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ocb extends AnimatorListenerAdapter {
    public final byte a;
    public final pcb b;

    public ocb(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.E = 1.0f;
                pcbVar.invalidate();
                pcbVar.H = null;
                return;
            case 1:
                pcbVar.m(((Float) pcbVar.w.getAnimatedValue()).floatValue());
                pcbVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                pcbVar.G = null;
                return;
        }
    }
}
