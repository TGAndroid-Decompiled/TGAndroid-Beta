package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final tc5 b;

    public oc5(tc5 tc5Var, byte b) {
        this.a = b;
        this.b = tc5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tc5 tc5Var = this.b;
        switch (b) {
            case 0:
                tc5Var.b.setVisibility(8);
                tc5Var.F = false;
                tc5Var.G = 0.0f;
                return;
            default:
                tc5Var.e.setVisibility(8);
                return;
        }
    }
}
