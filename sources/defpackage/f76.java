package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f76 extends AnimatorListenerAdapter {
    public final byte a;
    public final g76 b;
    public final h76 c;

    public f76(h76 h76Var, g76 g76Var, byte b) {
        this.a = b;
        this.c = h76Var;
        this.b = g76Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h76 h76Var = this.c;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                g76Var.f = null;
                h76Var.a();
                return;
            default:
                g76Var.f = null;
                h76Var.a();
                return;
        }
    }
}
