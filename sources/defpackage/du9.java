package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class du9 extends AnimatorListenerAdapter {
    public final byte a;
    public final eu9 b;

    public du9(eu9 eu9Var, byte b) {
        this.a = b;
        this.b = eu9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eu9 eu9Var = this.b;
        switch (b) {
            case 0:
                if (eu9Var.h != null) {
                    eu9Var.h = null;
                    eu9Var.e = 0.0f;
                    eu9Var.g();
                    eu9Var.n.e();
                    zk3 zk3Var = eu9Var.a;
                    if (zk3Var != null) {
                        zk3Var.onPause();
                        eu9Var.a.onFragmentDestroy();
                        eu9Var.removeAllViews();
                        eu9Var.a = null;
                        ru7.e().k(274, new Object[0]);
                    }
                    eu9Var.d(false);
                    return;
                }
                return;
            default:
                if (eu9Var.h != null) {
                    eu9Var.h = null;
                    eu9Var.d(true);
                    return;
                }
                return;
        }
    }
}
