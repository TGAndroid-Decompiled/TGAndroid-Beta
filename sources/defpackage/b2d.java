package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b2d extends AnimatorListenerAdapter {
    public final b32 a;
    public final o2d b;
    public final c2d c;

    public b2d(c2d c2dVar, b32 b32Var, o2d o2dVar) {
        this.c = c2dVar;
        this.a = b32Var;
        this.b = o2dVar;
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
            bm.w1(this.b);
        }
    }
}
