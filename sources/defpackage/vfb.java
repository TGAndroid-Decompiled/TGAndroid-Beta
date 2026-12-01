package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vfb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final ugb c;

    public vfb(ugb ugbVar, int i, int i2) {
        this.c = ugbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
