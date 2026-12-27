package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a66 extends AnimatorListenerAdapter {
    public final byte a;
    public final b66 b;

    public a66(b66 b66Var, byte b) {
        this.a = b;
        this.b = b66Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b66 b66Var = this.b;
        switch (b) {
            case 0:
                b66Var.e.W1 = null;
                b66Var.requestLayout();
                return;
            default:
                b66Var.e.W1 = null;
                b66Var.a = false;
                return;
        }
    }
}
