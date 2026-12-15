package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nv9 extends AnimatorListenerAdapter {
    public final byte a;
    public final ov9 b;

    public nv9(ov9 ov9Var, byte b) {
        this.a = b;
        this.b = ov9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ov9 ov9Var = this.b;
        switch (b) {
            case 0:
                if (ov9Var.h != null) {
                    ov9Var.h = null;
                    ov9Var.e = 0.0f;
                    ov9Var.g();
                    ov9Var.n.e();
                    nl3 nl3Var = ov9Var.a;
                    if (nl3Var != null) {
                        nl3Var.onPause();
                        ov9Var.a.onFragmentDestroy();
                        ov9Var.removeAllViews();
                        ov9Var.a = null;
                        sv7.e().k(274, new Object[0]);
                    }
                    ov9Var.d(false);
                    return;
                }
                return;
            default:
                if (ov9Var.h != null) {
                    ov9Var.h = null;
                    ov9Var.d(true);
                    return;
                }
                return;
        }
    }
}
