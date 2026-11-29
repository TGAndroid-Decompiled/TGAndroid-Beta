package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b61 extends AnimatorListenerAdapter {
    public final byte a;
    public final c61 b;

    public b61(c61 c61Var, byte b) {
        this.a = b;
        this.b = c61Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c61 c61Var = this.b;
        switch (b) {
            case 0:
                c61Var.N = false;
                c61Var.e.t(null, false, true);
                return;
            default:
                c61Var.U = 1.0f;
                c61Var.invalidate();
                return;
        }
    }
}
