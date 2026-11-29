package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q14 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final t34 c;

    public q14(t34 t34Var, boolean z, byte b) {
        this.a = b;
        this.c = t34Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t34 t34Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    t34Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    t34Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
