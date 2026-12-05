package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cib extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final bjb c;

    public cib(bjb bjbVar, int i, int i2) {
        this.c = bjbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
