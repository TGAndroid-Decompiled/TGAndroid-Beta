package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qt9 extends AnimatorListenerAdapter {
    public final byte a;
    public final rt9 b;

    public qt9(rt9 rt9Var, byte b) {
        this.a = b;
        this.b = rt9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rt9 rt9Var = this.b;
        switch (b) {
            case 0:
                if (rt9Var.h != null) {
                    rt9Var.h = null;
                    rt9Var.e = 0.0f;
                    rt9Var.g();
                    rt9Var.n.e();
                    wk3 wk3Var = rt9Var.a;
                    if (wk3Var != null) {
                        wk3Var.onPause();
                        rt9Var.a.onFragmentDestroy();
                        rt9Var.removeAllViews();
                        rt9Var.a = null;
                        yt7.e().k(274, new Object[0]);
                    }
                    rt9Var.d(false);
                    return;
                }
                return;
            default:
                if (rt9Var.h != null) {
                    rt9Var.h = null;
                    rt9Var.d(true);
                    return;
                }
                return;
        }
    }
}
