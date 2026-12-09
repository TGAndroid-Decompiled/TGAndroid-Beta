package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mu9 extends AnimatorListenerAdapter {
    public final byte a;
    public final nu9 b;

    public mu9(nu9 nu9Var, byte b) {
        this.a = b;
        this.b = nu9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nu9 nu9Var = this.b;
        switch (b) {
            case 0:
                if (nu9Var.h != null) {
                    nu9Var.h = null;
                    nu9Var.e = 0.0f;
                    nu9Var.g();
                    nu9Var.n.e();
                    al3 al3Var = nu9Var.a;
                    if (al3Var != null) {
                        al3Var.onPause();
                        nu9Var.a.onFragmentDestroy();
                        nu9Var.removeAllViews();
                        nu9Var.a = null;
                        dv7.e().k(274, new Object[0]);
                    }
                    nu9Var.d(false);
                    return;
                }
                return;
            default:
                if (nu9Var.h != null) {
                    nu9Var.h = null;
                    nu9Var.d(true);
                    return;
                }
                return;
        }
    }
}
