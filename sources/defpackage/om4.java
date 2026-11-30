package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class om4 extends AnimatorListenerAdapter {
    public final byte a;
    public final um4 b;

    public om4(um4 um4Var, byte b) {
        this.a = b;
        this.b = um4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        um4 um4Var = this.b;
        switch (b) {
            case 0:
                um4Var.a.c(false, true);
                return;
            default:
                um4Var.y = null;
                return;
        }
    }
}
