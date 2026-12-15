package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class okb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final nlb c;

    public okb(nlb nlbVar, int i, int i2) {
        this.c = nlbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
