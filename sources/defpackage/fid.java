package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fid extends AnimatorListenerAdapter {
    public final a52 a;
    public final ofd b;
    public final gid c;

    public fid(gid gidVar, a52 a52Var, ofd ofdVar) {
        this.c = gidVar;
        this.a = a52Var;
        this.b = ofdVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.c.b();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.b();
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            cn.x1(this.b);
        }
    }
}
