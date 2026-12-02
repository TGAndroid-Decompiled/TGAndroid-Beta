package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n76 extends AnimatorListenerAdapter {
    public final byte a;
    public final o76 b;
    public final p76 c;

    public n76(p76 p76Var, o76 o76Var, byte b) {
        this.a = b;
        this.c = p76Var;
        this.b = o76Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p76 p76Var = this.c;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                o76Var.f = null;
                p76Var.a();
                return;
            default:
                o76Var.f = null;
                p76Var.a();
                return;
        }
    }
}
