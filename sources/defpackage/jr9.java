package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jr9 extends AnimatorListenerAdapter {
    public final byte a;
    public final kr9 b;

    public jr9(kr9 kr9Var, byte b) {
        this.a = b;
        this.b = kr9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                if (kr9Var.h != null) {
                    kr9Var.h = null;
                    kr9Var.e = 0.0f;
                    kr9Var.g();
                    kr9Var.n.e();
                    xj3 xj3Var = kr9Var.a;
                    if (xj3Var != null) {
                        xj3Var.onPause();
                        kr9Var.a.onFragmentDestroy();
                        kr9Var.removeAllViews();
                        kr9Var.a = null;
                        nr7.e().k(272, new Object[0]);
                    }
                    kr9Var.d(false);
                    return;
                }
                return;
            default:
                if (kr9Var.h != null) {
                    kr9Var.h = null;
                    kr9Var.d(true);
                    return;
                }
                return;
        }
    }
}
