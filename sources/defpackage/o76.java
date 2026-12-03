package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o76 extends AnimatorListenerAdapter {
    public final byte a;
    public final p76 b;
    public final q76 c;

    public o76(q76 q76Var, p76 p76Var, byte b) {
        this.a = b;
        this.c = q76Var;
        this.b = p76Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q76 q76Var = this.c;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                p76Var.f = null;
                q76Var.a();
                return;
            default:
                p76Var.f = null;
                q76Var.a();
                return;
        }
    }
}
