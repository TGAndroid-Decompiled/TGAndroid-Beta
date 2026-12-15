package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class scb extends AnimatorListenerAdapter {
    public final byte a;
    public final tcb b;

    public scb(tcb tcbVar, byte b) {
        this.a = b;
        this.b = tcbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tcb tcbVar = this.b;
        switch (b) {
            case 0:
                tcbVar.s.setVisibility(8);
                return;
            case 1:
                tcbVar.s.setVisibility(8);
                return;
            default:
                tcbVar.s.setVisibility(8);
                return;
        }
    }
}
