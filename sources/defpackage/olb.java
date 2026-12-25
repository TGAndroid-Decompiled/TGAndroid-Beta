package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class olb extends AnimatorListenerAdapter {
    public final byte a;
    public final plb b;

    public olb(plb plbVar, byte b) {
        this.a = b;
        this.b = plbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        plb plbVar = this.b;
        switch (b) {
            case 0:
                plbVar.s.setVisibility(8);
                return;
            case 1:
                plbVar.s.setVisibility(8);
                return;
            default:
                plbVar.s.setVisibility(8);
                return;
        }
    }
}
