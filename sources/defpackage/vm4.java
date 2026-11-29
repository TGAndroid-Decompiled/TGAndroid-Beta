package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vm4 extends AnimatorListenerAdapter {
    public final byte a;
    public final an4 b;

    public vm4(an4 an4Var, byte b) {
        this.a = b;
        this.b = an4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        an4 an4Var = this.b;
        switch (b) {
            case 0:
                an4Var.a.c(false, true);
                return;
            default:
                an4Var.y = null;
                return;
        }
    }
}
