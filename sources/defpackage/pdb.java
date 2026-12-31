package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pdb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final neb c;

    public pdb(neb nebVar, int i, int i2) {
        this.c = nebVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
