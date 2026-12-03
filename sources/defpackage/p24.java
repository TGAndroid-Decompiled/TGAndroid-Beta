package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p24 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final s44 c;

    public p24(s44 s44Var, boolean z, byte b) {
        this.a = b;
        this.c = s44Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s44 s44Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    s44Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    s44Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
