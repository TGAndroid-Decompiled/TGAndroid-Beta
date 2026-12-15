package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vkb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final ulb c;

    public vkb(ulb ulbVar, int i, int i2) {
        this.c = ulbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
