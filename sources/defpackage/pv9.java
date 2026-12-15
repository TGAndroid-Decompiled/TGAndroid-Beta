package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pv9 extends AnimatorListenerAdapter {
    public final byte a;
    public final qv9 b;

    public pv9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qv9 qv9Var = this.b;
        switch (b) {
            case 0:
                if (qv9Var.h != null) {
                    qv9Var.h = null;
                    qv9Var.e = 0.0f;
                    qv9Var.g();
                    qv9Var.n.e();
                    nl3 nl3Var = qv9Var.a;
                    if (nl3Var != null) {
                        nl3Var.onPause();
                        qv9Var.a.onFragmentDestroy();
                        qv9Var.removeAllViews();
                        qv9Var.a = null;
                        uv7.e().k(274, new Object[0]);
                    }
                    qv9Var.d(false);
                    return;
                }
                return;
            default:
                if (qv9Var.h != null) {
                    qv9Var.h = null;
                    qv9Var.d(true);
                    return;
                }
                return;
        }
    }
}
