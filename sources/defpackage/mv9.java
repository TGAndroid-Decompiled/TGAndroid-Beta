package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mv9 extends AnimatorListenerAdapter {
    public final byte a;
    public final nv9 b;

    public mv9(nv9 nv9Var, byte b) {
        this.a = b;
        this.b = nv9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nv9 nv9Var = this.b;
        switch (b) {
            case 0:
                if (nv9Var.h != null) {
                    nv9Var.h = null;
                    nv9Var.e = 0.0f;
                    nv9Var.g();
                    nv9Var.n.e();
                    nl3 nl3Var = nv9Var.a;
                    if (nl3Var != null) {
                        nl3Var.onPause();
                        nv9Var.a.onFragmentDestroy();
                        nv9Var.removeAllViews();
                        nv9Var.a = null;
                        rv7.e().k(274, new Object[0]);
                    }
                    nv9Var.d(false);
                    return;
                }
                return;
            default:
                if (nv9Var.h != null) {
                    nv9Var.h = null;
                    nv9Var.d(true);
                    return;
                }
                return;
        }
    }
}
