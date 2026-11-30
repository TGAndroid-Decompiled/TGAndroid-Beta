package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ch6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ak6 b;

    public ch6(ak6 ak6Var, byte b) {
        this.a = b;
        this.b = ak6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                if (ak6Var.d == animator) {
                    ak6Var.d = null;
                    return;
                }
                return;
            default:
                ak6Var.c.setVisibility(8);
                if (ak6Var.d == animator) {
                    ak6Var.d = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.c.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
