package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vnb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final xnb c;

    public vnb(xnb xnbVar, int i, byte b) {
        this.a = b;
        this.c = xnbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        xnb xnbVar = this.c;
        switch (b) {
            case 0:
                xnbVar.r = 0;
                xnbVar.setBackgroundColor(i);
                xnbVar.invalidate();
                return;
            default:
                xnbVar.setBackgroundColor(i);
                xnbVar.r = 0;
                xnbVar.invalidate();
                return;
        }
    }
}
