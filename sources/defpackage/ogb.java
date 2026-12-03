package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ogb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final nhb c;

    public ogb(nhb nhbVar, int i, int i2) {
        this.c = nhbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
