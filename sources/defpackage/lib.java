package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lib extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final kjb c;

    public lib(kjb kjbVar, int i, int i2) {
        this.c = kjbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
