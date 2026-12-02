package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ko4 extends AnimatorListenerAdapter {
    public final byte a;
    public final qo4 b;

    public ko4(qo4 qo4Var, byte b) {
        this.a = b;
        this.b = qo4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qo4 qo4Var = this.b;
        switch (b) {
            case 0:
                qo4Var.a.c(false, true);
                return;
            default:
                qo4Var.y = null;
                return;
        }
    }
}
