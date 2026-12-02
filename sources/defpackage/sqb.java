package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sqb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final uqb c;

    public sqb(uqb uqbVar, int i, byte b) {
        this.a = b;
        this.c = uqbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        uqb uqbVar = this.c;
        switch (b) {
            case 0:
                uqbVar.r = 0;
                uqbVar.setBackgroundColor(i);
                uqbVar.invalidate();
                return;
            default:
                uqbVar.setBackgroundColor(i);
                uqbVar.r = 0;
                uqbVar.invalidate();
                return;
        }
    }
}
