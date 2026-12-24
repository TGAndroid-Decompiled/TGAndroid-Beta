package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m5d extends AnimatorListenerAdapter {
    public final u22 a;
    public final y5d b;
    public final n5d c;

    public m5d(n5d n5dVar, u22 u22Var, y5d y5dVar) {
        this.c = n5dVar;
        this.a = u22Var;
        this.b = y5dVar;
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
            bm.x1(this.b);
        }
    }
}
