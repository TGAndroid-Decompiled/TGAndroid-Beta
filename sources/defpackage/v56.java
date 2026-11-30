package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v56 extends AnimatorListenerAdapter {
    public final byte a;
    public final w56 b;
    public final x56 c;

    public v56(x56 x56Var, w56 w56Var, byte b) {
        this.a = b;
        this.c = x56Var;
        this.b = w56Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x56 x56Var = this.c;
        w56 w56Var = this.b;
        switch (b) {
            case 0:
                w56Var.f = null;
                x56Var.a();
                return;
            default:
                w56Var.f = null;
                x56Var.a();
                return;
        }
    }
}
