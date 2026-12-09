package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i0d extends AnimatorListenerAdapter {
    public final f32 a;
    public final v0d b;
    public final j0d c;

    public i0d(j0d j0dVar, f32 f32Var, v0d v0dVar) {
        this.c = j0dVar;
        this.a = f32Var;
        this.b = v0dVar;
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
