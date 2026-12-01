package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u14 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final x34 c;

    public u14(x34 x34Var, boolean z, byte b) {
        this.a = b;
        this.c = x34Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x34 x34Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    x34Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    x34Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
