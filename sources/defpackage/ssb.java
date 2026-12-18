package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ssb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final qtb c;

    public ssb(qtb qtbVar, int i, int i2) {
        this.c = qtbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
