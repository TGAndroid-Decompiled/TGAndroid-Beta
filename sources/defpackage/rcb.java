package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rcb extends AnimatorListenerAdapter {
    public final byte a;
    public final scb b;

    public rcb(scb scbVar, byte b) {
        this.a = b;
        this.b = scbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        scb scbVar = this.b;
        switch (b) {
            case 0:
                scbVar.s.setVisibility(8);
                return;
            case 1:
                scbVar.s.setVisibility(8);
                return;
            default:
                scbVar.s.setVisibility(8);
                return;
        }
    }
}
