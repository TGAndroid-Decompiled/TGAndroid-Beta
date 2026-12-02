package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class as9 extends AnimatorListenerAdapter {
    public final byte a;
    public final bs9 b;

    public as9(bs9 bs9Var, byte b) {
        this.a = b;
        this.b = bs9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bs9 bs9Var = this.b;
        switch (b) {
            case 0:
                if (bs9Var.h != null) {
                    bs9Var.h = null;
                    bs9Var.e = 0.0f;
                    bs9Var.g();
                    bs9Var.n.e();
                    qk3 qk3Var = bs9Var.a;
                    if (qk3Var != null) {
                        qk3Var.onPause();
                        bs9Var.a.onFragmentDestroy();
                        bs9Var.removeAllViews();
                        bs9Var.a = null;
                        es7.e().k(272, new Object[0]);
                    }
                    bs9Var.d(false);
                    return;
                }
                return;
            default:
                if (bs9Var.h != null) {
                    bs9Var.h = null;
                    bs9Var.d(true);
                    return;
                }
                return;
        }
    }
}
