package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jnb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final lnb c;

    public jnb(lnb lnbVar, int i, byte b) {
        this.a = b;
        this.c = lnbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        lnb lnbVar = this.c;
        switch (b) {
            case 0:
                lnbVar.r = 0;
                lnbVar.setBackgroundColor(i);
                lnbVar.invalidate();
                return;
            default:
                lnbVar.setBackgroundColor(i);
                lnbVar.r = 0;
                lnbVar.invalidate();
                return;
        }
    }
}
