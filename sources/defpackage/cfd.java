package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cfd extends AnimatorListenerAdapter {
    public final a52 a;
    public final ofd b;
    public final dfd c;

    public cfd(dfd dfdVar, a52 a52Var, ofd ofdVar) {
        this.c = dfdVar;
        this.a = a52Var;
        this.b = ofdVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.c.a(false);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.a(true);
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            cn.x1(this.b);
        }
    }
}
