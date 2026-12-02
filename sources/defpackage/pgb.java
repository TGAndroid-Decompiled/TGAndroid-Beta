package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pgb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final ohb c;

    public pgb(ohb ohbVar, int i, int i2) {
        this.c = ohbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
