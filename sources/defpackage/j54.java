package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j54 extends AnimatorListenerAdapter {
    public final byte a;
    public final m54 b;

    public j54(m54 m54Var, byte b) {
        this.a = b;
        this.b = m54Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m54 m54Var = this.b;
        switch (b) {
            case 0:
                if (animator == m54Var.c0) {
                    m54Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == m54Var.d0) {
                    m54Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == m54Var.R) {
                    m54Var.R = null;
                    m54Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == m54Var.S) {
                    m54Var.S = null;
                    return;
                }
                return;
            default:
                if (!m54Var.n0) {
                    hm.B2(m54Var.J);
                    m54Var.J = null;
                    return;
                }
                return;
        }
    }
}
