package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gq9 extends AnimatorListenerAdapter {
    public final byte a;
    public final hq9 b;

    public gq9(hq9 hq9Var, byte b) {
        this.a = b;
        this.b = hq9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hq9 hq9Var = this.b;
        switch (b) {
            case 0:
                if (hq9Var.h != null) {
                    hq9Var.h = null;
                    hq9Var.e = 0.0f;
                    hq9Var.g();
                    hq9Var.n.e();
                    ej3 ej3Var = hq9Var.a;
                    if (ej3Var != null) {
                        ej3Var.onPause();
                        hq9Var.a.onFragmentDestroy();
                        hq9Var.removeAllViews();
                        hq9Var.a = null;
                        lq7.e().k(272, new Object[0]);
                    }
                    hq9Var.d(false);
                    return;
                }
                return;
            default:
                if (hq9Var.h != null) {
                    hq9Var.h = null;
                    hq9Var.d(true);
                    return;
                }
                return;
        }
    }
}
