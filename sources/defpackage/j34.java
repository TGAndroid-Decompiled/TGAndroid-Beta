package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j34 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final m54 c;

    public j34(m54 m54Var, boolean z, byte b) {
        this.a = b;
        this.c = m54Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m54 m54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    m54Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    m54Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
