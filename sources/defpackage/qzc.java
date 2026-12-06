package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qzc extends AnimatorListenerAdapter {
    public final b32 a;
    public final c0d b;
    public final rzc c;

    public qzc(rzc rzcVar, b32 b32Var, c0d c0dVar) {
        this.c = rzcVar;
        this.a = b32Var;
        this.b = c0dVar;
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
            ul.v1(this.b);
        }
    }
}
