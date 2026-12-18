package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qjd extends AnimatorListenerAdapter {
    public final byte a;
    public final rjd b;

    public qjd(rjd rjdVar, byte b) {
        this.a = b;
        this.b = rjdVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rjd rjdVar = this.b;
        switch (b) {
            case 0:
                rjdVar.H = null;
                return;
            default:
                rjdVar.H = null;
                return;
        }
    }
}
