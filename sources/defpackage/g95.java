package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g95 extends AnimatorListenerAdapter {
    public final byte a;
    public final ha5 b;

    public g95(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ha5 ha5Var = this.b;
        switch (b) {
            case 0:
                ha5Var.O1.setVisibility(4);
                ha5Var.P1.setVisibility(4);
                ha5Var.N1.setVisibility(4);
                return;
            default:
                ha5Var.a2 = null;
                return;
        }
    }
}
