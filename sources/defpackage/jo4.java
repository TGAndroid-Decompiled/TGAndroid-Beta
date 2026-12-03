package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final po4 b;

    public jo4(po4 po4Var, byte b) {
        this.a = b;
        this.b = po4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        po4 po4Var = this.b;
        switch (b) {
            case 0:
                po4Var.a.c(false, true);
                return;
            default:
                po4Var.y = null;
                return;
        }
    }
}
