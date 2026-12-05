package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qx9 extends AnimatorListenerAdapter {
    public final byte a;
    public final wx9 b;

    public qx9(wx9 wx9Var, byte b) {
        this.a = b;
        this.b = wx9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wx9 wx9Var = this.b;
        switch (b) {
            case 0:
                wx9Var.Y = null;
                return;
            case 1:
                wx9Var.V = null;
                return;
            default:
                wx9Var.p0 = null;
                return;
        }
    }
}
