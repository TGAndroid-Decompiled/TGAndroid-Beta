package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nc8 extends AnimatorListenerAdapter {
    public final byte a;
    public final qc8 b;

    public nc8(qc8 qc8Var, byte b) {
        this.a = b;
        this.b = qc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qc8 qc8Var = this.b;
        switch (b) {
            case 0:
                qc8Var.s1 = null;
                return;
            default:
                qc8Var.t1 = null;
                return;
        }
    }
}
