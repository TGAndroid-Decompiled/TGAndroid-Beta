package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s1d extends AnimatorListenerAdapter {
    public final b32 a;
    public final f2d b;
    public final t1d c;

    public s1d(t1d t1dVar, b32 b32Var, f2d f2dVar) {
        this.c = t1dVar;
        this.a = b32Var;
        this.b = f2dVar;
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
