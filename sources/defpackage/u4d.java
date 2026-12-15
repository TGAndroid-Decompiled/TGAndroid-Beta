package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u4d extends AnimatorListenerAdapter {
    public final b32 a;
    public final f2d b;
    public final v4d c;

    public u4d(v4d v4dVar, b32 b32Var, f2d f2dVar) {
        this.c = v4dVar;
        this.a = b32Var;
        this.b = f2dVar;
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
