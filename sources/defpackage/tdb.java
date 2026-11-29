package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tdb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final seb c;

    public tdb(seb sebVar, int i, int i2) {
        this.c = sebVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
