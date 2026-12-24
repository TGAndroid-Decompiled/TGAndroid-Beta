package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tub extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final svb c;

    public tub(svb svbVar, int i, int i2) {
        this.c = svbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
