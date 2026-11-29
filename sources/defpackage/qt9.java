package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qt9 extends AnimatorListenerAdapter {
    public final byte a;
    public final wt9 b;

    public qt9(wt9 wt9Var, byte b) {
        this.a = b;
        this.b = wt9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wt9 wt9Var = this.b;
        switch (b) {
            case 0:
                wt9Var.Y = null;
                return;
            case 1:
                wt9Var.V = null;
                return;
            default:
                wt9Var.p0 = null;
                return;
        }
    }
}
