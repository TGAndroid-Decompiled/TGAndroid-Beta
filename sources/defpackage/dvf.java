package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dvf extends AnimatorListenerAdapter {
    public final byte a;
    public final evf b;

    public dvf(evf evfVar, byte b) {
        this.a = b;
        this.b = evfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        evf evfVar = this.b;
        switch (b) {
            case 0:
                evfVar.b.setVisibility(8);
                return;
            default:
                evfVar.c.setVisibility(8);
                return;
        }
    }
}
