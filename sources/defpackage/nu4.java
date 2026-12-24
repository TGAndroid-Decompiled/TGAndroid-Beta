package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nu4 extends AnimatorListenerAdapter {
    public final byte a;
    public final su4 b;

    public nu4(su4 su4Var, byte b) {
        this.a = b;
        this.b = su4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        su4 su4Var = this.b;
        switch (b) {
            case 0:
                su4Var.a.c(false, true);
                return;
            default:
                su4Var.z = null;
                return;
        }
    }
}
