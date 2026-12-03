package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rqb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final tqb c;

    public rqb(tqb tqbVar, int i, byte b) {
        this.a = b;
        this.c = tqbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        tqb tqbVar = this.c;
        switch (b) {
            case 0:
                tqbVar.r = 0;
                tqbVar.setBackgroundColor(i);
                tqbVar.invalidate();
                return;
            default:
                tqbVar.setBackgroundColor(i);
                tqbVar.r = 0;
                tqbVar.invalidate();
                return;
        }
    }
}
