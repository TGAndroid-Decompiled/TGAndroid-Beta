package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l3d extends AnimatorListenerAdapter {
    public final f32 a;
    public final v0d b;
    public final m3d c;

    public l3d(m3d m3dVar, f32 f32Var, v0d v0dVar) {
        this.c = m3dVar;
        this.a = f32Var;
        this.b = v0dVar;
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
