package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f61 extends AnimatorListenerAdapter {
    public final byte a;
    public final g61 b;

    public f61(g61 g61Var, byte b) {
        this.a = b;
        this.b = g61Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g61 g61Var = this.b;
        switch (b) {
            case 0:
                g61Var.N = false;
                g61Var.e.t(null, false, true);
                return;
            default:
                g61Var.U = 1.0f;
                g61Var.invalidate();
                return;
        }
    }
}
