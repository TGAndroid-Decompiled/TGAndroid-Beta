package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l74 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final n94 c;

    public l74(n94 n94Var, boolean z, byte b) {
        this.a = b;
        this.c = n94Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n94 n94Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    n94Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    n94Var.H.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
