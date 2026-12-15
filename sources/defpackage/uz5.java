package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uz5 extends AnimatorListenerAdapter {
    public final byte a;
    public final vz5 b;

    public uz5(vz5 vz5Var, byte b) {
        this.a = b;
        this.b = vz5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vz5 vz5Var = this.b;
        switch (b) {
            case 0:
                vz5Var.e.T1 = null;
                vz5Var.requestLayout();
                return;
            default:
                vz5Var.e.T1 = null;
                vz5Var.a = false;
                return;
        }
    }
}
