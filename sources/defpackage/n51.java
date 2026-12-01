package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n51 extends AnimatorListenerAdapter {
    public final byte a;
    public final o51 b;

    public n51(o51 o51Var, byte b) {
        this.a = b;
        this.b = o51Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o51 o51Var = this.b;
        switch (b) {
            case 0:
                o51Var.N = false;
                o51Var.e.t(null, false, true);
                return;
            default:
                o51Var.U = 1.0f;
                o51Var.invalidate();
                return;
        }
    }
}
