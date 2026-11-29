package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ip9 extends AnimatorListenerAdapter {
    public final byte a;
    public final jp9 b;

    public ip9(jp9 jp9Var, byte b) {
        this.a = b;
        this.b = jp9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jp9 jp9Var = this.b;
        switch (b) {
            case 0:
                if (jp9Var.h != null) {
                    jp9Var.h = null;
                    jp9Var.e = 0.0f;
                    jp9Var.g();
                    jp9Var.n.e();
                    zj3 zj3Var = jp9Var.a;
                    if (zj3Var != null) {
                        zj3Var.onPause();
                        jp9Var.a.onFragmentDestroy();
                        jp9Var.removeAllViews();
                        jp9Var.a = null;
                        op7.e().k(272, new Object[0]);
                    }
                    jp9Var.d(false);
                    return;
                }
                return;
            default:
                if (jp9Var.h != null) {
                    jp9Var.h = null;
                    jp9Var.d(true);
                    return;
                }
                return;
        }
    }
}
