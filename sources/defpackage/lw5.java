package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lw5 extends AnimatorListenerAdapter {
    public final byte a;
    public final mw5 b;

    public lw5(mw5 mw5Var, byte b) {
        this.a = b;
        this.b = mw5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mw5 mw5Var = this.b;
        switch (b) {
            case 0:
                mw5Var.e.T1 = null;
                mw5Var.requestLayout();
                return;
            default:
                mw5Var.e.T1 = null;
                mw5Var.a = false;
                return;
        }
    }
}
