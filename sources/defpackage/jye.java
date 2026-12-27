package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jye extends AnimatorListenerAdapter {
    public final t42 a;
    public final vye b;
    public final kye c;

    public jye(kye kyeVar, t42 t42Var, vye vyeVar) {
        this.c = kyeVar;
        this.a = t42Var;
        this.b = vyeVar;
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
            an.x1(this.b);
        }
    }
}
