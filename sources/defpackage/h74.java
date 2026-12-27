package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h74 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final j94 c;

    public h74(j94 j94Var, boolean z, byte b) {
        this.a = b;
        this.c = j94Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j94 j94Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j94Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    j94Var.H.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
