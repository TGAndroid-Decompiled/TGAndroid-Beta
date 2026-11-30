package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mv5 extends AnimatorListenerAdapter {
    public final byte a;
    public final nv5 b;

    public mv5(nv5 nv5Var, byte b) {
        this.a = b;
        this.b = nv5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nv5 nv5Var = this.b;
        switch (b) {
            case 0:
                nv5Var.e.X1 = null;
                nv5Var.requestLayout();
                return;
            default:
                nv5Var.e.X1 = null;
                nv5Var.a = false;
                return;
        }
    }
}
