package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class da6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ea6 b;
    public final fa6 c;

    public da6(fa6 fa6Var, ea6 ea6Var, byte b) {
        this.a = b;
        this.c = fa6Var;
        this.b = ea6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fa6 fa6Var = this.c;
        ea6 ea6Var = this.b;
        switch (b) {
            case 0:
                ea6Var.f = null;
                fa6Var.a();
                return;
            default:
                ea6Var.f = null;
                fa6Var.a();
                return;
        }
    }
}
