package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g5d extends AnimatorListenerAdapter {
    public final b32 a;
    public final q2d b;
    public final h5d c;

    public g5d(h5d h5dVar, b32 b32Var, q2d q2dVar) {
        this.c = h5dVar;
        this.a = b32Var;
        this.b = q2dVar;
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
