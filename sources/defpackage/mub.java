package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mub extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final lvb c;

    public mub(lvb lvbVar, int i, int i2) {
        this.c = lvbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
