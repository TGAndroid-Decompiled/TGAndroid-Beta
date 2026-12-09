package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hjb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final gkb c;

    public hjb(gkb gkbVar, int i, int i2) {
        this.c = gkbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
