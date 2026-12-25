package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rdd extends AnimatorListenerAdapter {
    public final y42 a;
    public final ded b;
    public final sdd c;

    public rdd(sdd sddVar, y42 y42Var, ded dedVar) {
        this.c = sddVar;
        this.a = y42Var;
        this.b = dedVar;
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
