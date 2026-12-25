package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lu4 extends AnimatorListenerAdapter {
    public final byte a;
    public final qu4 b;

    public lu4(qu4 qu4Var, byte b) {
        this.a = b;
        this.b = qu4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qu4 qu4Var = this.b;
        switch (b) {
            case 0:
                qu4Var.a.c(false, true);
                return;
            default:
                qu4Var.z = null;
                return;
        }
    }
}
