package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class upb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final wpb c;

    public upb(wpb wpbVar, int i, byte b) {
        this.a = b;
        this.c = wpbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        wpb wpbVar = this.c;
        switch (b) {
            case 0:
                wpbVar.r = 0;
                wpbVar.setBackgroundColor(i);
                wpbVar.invalidate();
                return;
            default:
                wpbVar.setBackgroundColor(i);
                wpbVar.r = 0;
                wpbVar.invalidate();
                return;
        }
    }
}
