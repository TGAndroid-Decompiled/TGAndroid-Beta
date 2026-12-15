package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tz9 extends AnimatorListenerAdapter {
    public final byte a;
    public final zz9 b;

    public tz9(zz9 zz9Var, byte b) {
        this.a = b;
        this.b = zz9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zz9 zz9Var = this.b;
        switch (b) {
            case 0:
                zz9Var.Y = null;
                return;
            case 1:
                zz9Var.V = null;
                return;
            default:
                zz9Var.p0 = null;
                return;
        }
    }
}
