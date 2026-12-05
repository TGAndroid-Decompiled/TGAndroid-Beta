package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ft9 extends AnimatorListenerAdapter {
    public final byte a;
    public final gt9 b;

    public ft9(gt9 gt9Var, byte b) {
        this.a = b;
        this.b = gt9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gt9 gt9Var = this.b;
        switch (b) {
            case 0:
                if (gt9Var.h != null) {
                    gt9Var.h = null;
                    gt9Var.e = 0.0f;
                    gt9Var.g();
                    gt9Var.n.e();
                    qk3 qk3Var = gt9Var.a;
                    if (qk3Var != null) {
                        qk3Var.onPause();
                        gt9Var.a.onFragmentDestroy();
                        gt9Var.removeAllViews();
                        gt9Var.a = null;
                        rt7.e().k(274, new Object[0]);
                    }
                    gt9Var.d(false);
                    return;
                }
                return;
            default:
                if (gt9Var.h != null) {
                    gt9Var.h = null;
                    gt9Var.d(true);
                    return;
                }
                return;
        }
    }
}
