package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hw9 extends AnimatorListenerAdapter {
    public final byte a;
    public final iw9 b;

    public hw9(iw9 iw9Var, byte b) {
        this.a = b;
        this.b = iw9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        iw9 iw9Var = this.b;
        switch (b) {
            case 0:
                if (iw9Var.h != null) {
                    iw9Var.h = null;
                    iw9Var.e = 0.0f;
                    iw9Var.g();
                    iw9Var.n.e();
                    bm3 bm3Var = iw9Var.a;
                    if (bm3Var != null) {
                        bm3Var.onPause();
                        iw9Var.a.onFragmentDestroy();
                        iw9Var.removeAllViews();
                        iw9Var.a = null;
                        ex7.e().k(278, new Object[0]);
                    }
                    iw9Var.d(false);
                    return;
                }
                return;
            default:
                if (iw9Var.h != null) {
                    iw9Var.h = null;
                    iw9Var.d(true);
                    return;
                }
                return;
        }
    }
}
