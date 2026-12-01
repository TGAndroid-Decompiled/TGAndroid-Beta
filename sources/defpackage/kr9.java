package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kr9 extends AnimatorListenerAdapter {
    public final byte a;
    public final lr9 b;

    public kr9(lr9 lr9Var, byte b) {
        this.a = b;
        this.b = lr9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lr9 lr9Var = this.b;
        switch (b) {
            case 0:
                if (lr9Var.h != null) {
                    lr9Var.h = null;
                    lr9Var.e = 0.0f;
                    lr9Var.g();
                    lr9Var.n.e();
                    xj3 xj3Var = lr9Var.a;
                    if (xj3Var != null) {
                        xj3Var.onPause();
                        lr9Var.a.onFragmentDestroy();
                        lr9Var.removeAllViews();
                        lr9Var.a = null;
                        or7.e().k(272, new Object[0]);
                    }
                    lr9Var.d(false);
                    return;
                }
                return;
            default:
                if (lr9Var.h != null) {
                    lr9Var.h = null;
                    lr9Var.d(true);
                    return;
                }
                return;
        }
    }
}
