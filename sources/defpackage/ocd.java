package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ocd extends AnimatorListenerAdapter {
    public final d42 a;
    public final add b;
    public final pcd c;

    public ocd(pcd pcdVar, d42 d42Var, add addVar) {
        this.c = pcdVar;
        this.a = d42Var;
        this.b = addVar;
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
            cm.w1(this.b);
        }
    }
}
