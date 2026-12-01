package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gr9 extends AnimatorListenerAdapter {
    public final byte a;
    public final hr9 b;

    public gr9(hr9 hr9Var, byte b) {
        this.a = b;
        this.b = hr9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hr9 hr9Var = this.b;
        switch (b) {
            case 0:
                if (hr9Var.h != null) {
                    hr9Var.h = null;
                    hr9Var.e = 0.0f;
                    hr9Var.g();
                    hr9Var.n.e();
                    xj3 xj3Var = hr9Var.a;
                    if (xj3Var != null) {
                        xj3Var.onPause();
                        hr9Var.a.onFragmentDestroy();
                        hr9Var.removeAllViews();
                        hr9Var.a = null;
                        kr7.e().k(272, new Object[0]);
                    }
                    hr9Var.d(false);
                    return;
                }
                return;
            default:
                if (hr9Var.h != null) {
                    hr9Var.h = null;
                    hr9Var.d(true);
                    return;
                }
                return;
        }
    }
}
