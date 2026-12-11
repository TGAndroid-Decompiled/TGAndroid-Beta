package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cjb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final bkb c;

    public cjb(bkb bkbVar, int i, int i2) {
        this.c = bkbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
