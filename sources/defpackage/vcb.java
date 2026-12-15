package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vcb extends AnimatorListenerAdapter {
    public final byte a;
    public final wcb b;

    public vcb(wcb wcbVar, byte b) {
        this.a = b;
        this.b = wcbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wcb wcbVar = this.b;
        switch (b) {
            case 0:
                wcbVar.s.setVisibility(8);
                return;
            case 1:
                wcbVar.s.setVisibility(8);
                return;
            default:
                wcbVar.s.setVisibility(8);
                return;
        }
    }
}
