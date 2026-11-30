package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class reb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final qfb c;

    public reb(qfb qfbVar, int i, int i2) {
        this.c = qfbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
