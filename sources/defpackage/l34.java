package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l34 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final n54 c;

    public l34(n54 n54Var, boolean z, byte b) {
        this.a = b;
        this.c = n54Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n54 n54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    n54Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    n54Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
