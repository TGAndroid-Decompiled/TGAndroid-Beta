package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kdb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final jeb c;

    public kdb(jeb jebVar, int i, int i2) {
        this.c = jebVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
