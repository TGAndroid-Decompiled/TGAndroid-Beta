package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v24 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final y44 c;

    public v24(y44 y44Var, boolean z, byte b) {
        this.a = b;
        this.c = y44Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y44 y44Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    y44Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    y44Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
