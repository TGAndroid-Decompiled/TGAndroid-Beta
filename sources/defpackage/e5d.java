package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e5d extends AnimatorListenerAdapter {
    public final b32 a;
    public final o2d b;
    public final f5d c;

    public e5d(f5d f5dVar, b32 b32Var, o2d o2dVar) {
        this.c = f5dVar;
        this.a = b32Var;
        this.b = o2dVar;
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
