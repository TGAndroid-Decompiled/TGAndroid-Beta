package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b3d extends AnimatorListenerAdapter {
    public final b32 a;
    public final m0d b;
    public final c3d c;

    public b3d(c3d c3dVar, b32 b32Var, m0d m0dVar) {
        this.c = c3dVar;
        this.a = b32Var;
        this.b = m0dVar;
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
            am.w1(this.b);
        }
    }
}
