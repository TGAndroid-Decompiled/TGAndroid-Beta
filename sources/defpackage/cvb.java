package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cvb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final evb c;

    public cvb(evb evbVar, int i, byte b) {
        this.a = b;
        this.c = evbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        evb evbVar = this.c;
        switch (b) {
            case 0:
                evbVar.r = 0;
                evbVar.setBackgroundColor(i);
                evbVar.invalidate();
                return;
            default:
                evbVar.setBackgroundColor(i);
                evbVar.r = 0;
                evbVar.invalidate();
                return;
        }
    }
}
