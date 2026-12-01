package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sfb extends AnimatorListenerAdapter {
    public final byte a;
    public final byte b;
    public final rgb c;

    public sfb(rgb rgbVar, int i, int i2) {
        this.c = rgbVar;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.M(this.a, this.b);
    }
}
