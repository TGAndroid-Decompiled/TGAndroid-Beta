package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kx9 extends AnimatorListenerAdapter {
    public final byte a;
    public final lx9 b;

    public kx9(lx9 lx9Var, byte b) {
        this.a = b;
        this.b = lx9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lx9 lx9Var = this.b;
        switch (b) {
            case 0:
                if (lx9Var.h != null) {
                    lx9Var.h = null;
                    lx9Var.e = 0.0f;
                    lx9Var.g();
                    lx9Var.n.e();
                    ml3 ml3Var = lx9Var.a;
                    if (ml3Var != null) {
                        ml3Var.onPause();
                        lx9Var.a.onFragmentDestroy();
                        lx9Var.removeAllViews();
                        lx9Var.a = null;
                        xw7.e().k(277, new Object[0]);
                    }
                    lx9Var.d(false);
                    return;
                }
                return;
            default:
                if (lx9Var.h != null) {
                    lx9Var.h = null;
                    lx9Var.d(true);
                    return;
                }
                return;
        }
    }
}
