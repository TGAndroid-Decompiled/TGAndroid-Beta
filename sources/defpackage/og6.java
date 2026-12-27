package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class og6 extends AnimatorListenerAdapter {
    public final byte a;
    public final pg6 b;
    public final qg6 c;

    public og6(qg6 qg6Var, pg6 pg6Var, byte b) {
        this.a = b;
        this.c = qg6Var;
        this.b = pg6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qg6 qg6Var = this.c;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                pg6Var.f = null;
                qg6Var.a();
                return;
            default:
                pg6Var.f = null;
                qg6Var.a();
                return;
        }
    }
}
