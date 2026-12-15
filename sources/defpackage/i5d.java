package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i5d extends AnimatorListenerAdapter {
    public final b32 a;
    public final t2d b;
    public final j5d c;

    public i5d(j5d j5dVar, b32 b32Var, t2d t2dVar) {
        this.c = j5dVar;
        this.a = b32Var;
        this.b = t2dVar;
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
            bm.w1(this.b);
        }
    }
}
