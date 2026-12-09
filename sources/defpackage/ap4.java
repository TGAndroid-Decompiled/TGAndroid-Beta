package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ap4 extends AnimatorListenerAdapter {
    public final byte a;
    public final gp4 b;

    public ap4(gp4 gp4Var, byte b) {
        this.a = b;
        this.b = gp4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gp4 gp4Var = this.b;
        switch (b) {
            case 0:
                gp4Var.a.c(false, true);
                return;
            default:
                gp4Var.y = null;
                return;
        }
    }
}
