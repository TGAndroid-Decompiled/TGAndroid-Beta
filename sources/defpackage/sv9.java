package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sv9 extends AnimatorListenerAdapter {
    public final byte a;
    public final yv9 b;

    public sv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.Y = null;
                return;
            case 1:
                yv9Var.V = null;
                return;
            default:
                yv9Var.p0 = null;
                return;
        }
    }
}
