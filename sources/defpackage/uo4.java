package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ap4 b;

    public uo4(ap4 ap4Var, byte b) {
        this.a = b;
        this.b = ap4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ap4 ap4Var = this.b;
        switch (b) {
            case 0:
                ap4Var.a.c(false, true);
                return;
            default:
                ap4Var.y = null;
                return;
        }
    }
}
