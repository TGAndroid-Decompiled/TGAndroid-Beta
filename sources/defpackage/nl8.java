package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nl8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ol8 b;

    public nl8(ol8 ol8Var, byte b) {
        this.a = b;
        this.b = ol8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ol8 ol8Var = this.b;
        switch (b) {
            case 0:
                ol8Var.a.n.setVisibility(8);
                return;
            default:
                ol8Var.a.h.setVisibility(8);
                return;
        }
    }
}
