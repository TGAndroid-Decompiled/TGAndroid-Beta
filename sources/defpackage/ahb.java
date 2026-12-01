package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ahb extends AnimatorListenerAdapter {
    public final byte a;
    public final chb b;

    public ahb(chb chbVar, byte b) {
        this.a = b;
        this.b = chbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        chb chbVar = this.b;
        switch (b) {
            case 0:
                ohb ohbVar = chbVar.y0;
                ohbVar.Y = 0.0f;
                ohbVar.V();
                return;
            default:
                ohb ohbVar2 = chbVar.y0;
                ohbVar2.X = 0.0f;
                ohbVar2.a0 = 0.0f;
                ohbVar2.V();
                return;
        }
    }
}
